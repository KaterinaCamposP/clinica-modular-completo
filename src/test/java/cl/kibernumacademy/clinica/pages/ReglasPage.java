package cl.kibernumacademy.clinica.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import cl.kibernumacademy.clinica.hooks.DriverHolder;
import java.time.Duration;

public class ReglasPage {
    // Localizadores
    private By userField = By.id("username");
    private By passwordField = By.id("password");
    private By btnLogin = By.xpath("//form[@id='login-form']//button[@type='submit']");
    private By nombrePaciente = By.id("nombre");
    private By diagnosticoField = By.id("diagnostico");
    private By edadField = By.id("edad");
    private By tratamientoField = By.id("tratamiento");

    private By guardarFichaButton = By.cssSelector("button.btn.btn-success");
    //private By messageError = By.cssSelector("#record-message .alert");

    private By mensajeAlerta = By.cssSelector("#record-message .alert");

    private WebDriver getDriver() {
        return DriverHolder.get();
    }

    // Metodos

    public void navigateTo() {
        getDriver().get("https://clinica-modular.netlify.app/");
    }

    public void login(String usuario, String password) {
        WebDriver driver = getDriver();
        driver.findElement(userField).sendKeys(usuario);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(btnLogin).click();
    }

    public void completarFicha(String nombre, String diagnostico, int edad,
            String tratamiento) {
        WebDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.findElement(nombrePaciente).clear();
        driver.findElement(nombrePaciente).sendKeys(nombre);

        driver.findElement(diagnosticoField).clear();
        driver.findElement(diagnosticoField).sendKeys(diagnostico);

        driver.findElement(edadField).clear();
        driver.findElement(edadField).sendKeys(String.valueOf(edad));

        driver.findElement(tratamientoField).clear();
        driver.findElement(tratamientoField).sendKeys(tratamiento);

        wait.until(ExpectedConditions.elementToBeClickable(guardarFichaButton));
        driver.findElement(guardarFichaButton).click();
    }

    public String obtenerMensaje() {
        WebDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(mensajeAlerta));

        WebElement mensajeElement = driver.findElement(mensajeAlerta);
        return mensajeElement.getText();
    }
}
