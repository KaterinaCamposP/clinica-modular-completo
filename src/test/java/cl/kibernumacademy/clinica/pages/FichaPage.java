package cl.kibernumacademy.clinica.pages;

import cl.kibernumacademy.clinica.hooks.DriverHolder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class FichaPage {
    // Localizadores
    private By nombrePaciente = By.id("nombre");
    private By diagnosticoField = By.id("diagnostico");
    private By edadField = By.id("edad");
    private By tratamientoField = By.id("tratamiento");
    private By guardarFichaButton = By.xpath("//*[@id=\"record-form\"]/button");
    private By messageError = By.xpath("//*[@id=\"record-message\"]/div");

    // retornar driver web
    private WebDriver getDriver() {
        return DriverHolder.get();
    }



    public void llenarFicha(String nombre, String diagnostico, int edad, String tratamiento ) {
        WebDriver driver = getDriver();
        driver.findElement(nombrePaciente).sendKeys(nombre);
        driver.findElement(diagnosticoField).sendKeys(diagnostico);
        driver.findElement(edadField).sendKeys(String.valueOf(edad));
        driver.findElement(tratamientoField).sendKeys(tratamiento);
        driver.findElement(guardarFichaButton).click();
    }

    public String obtenerError() {
        List<WebElement> messageErrors = getDriver().findElements(messageError);
        return messageErrors.isEmpty()?"": messageErrors.get(0).getText().trim();
    }




}
