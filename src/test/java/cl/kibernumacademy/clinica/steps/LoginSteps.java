package cl.kibernumacademy.clinica.steps;



import org.junit.jupiter.api.Assertions;

import cl.kibernumacademy.clinica.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
  LoginPage loginPage;

  @Given("el médico abre la página de login")
  public void  el_médico_abre_la_página_de_login() {
    // new LoginPage().abrir();
    loginPage = new LoginPage();
    loginPage.abrir();
  }

  @When("ingresa credenciales válidas")
  public void ingresa_credenciales_válidas() {
    loginPage = new LoginPage();
    loginPage.login("doctor", "password");
  }

  @Then("accede al registro de ficha clínica")
  public void accede_al_registro_de_ficha_clínica() {
    loginPage = new LoginPage();
    Assertions.assertTrue(loginPage.obtenerError().isEmpty(), "No debería haber un mensaje de error");
  }

  // Login fallido
  @When("ingresa credenciales inválidas")
  public void ingresa_credenciales_inválidas() {
    loginPage = new LoginPage();
    loginPage.login("userError", "faild");
  }

  @Then("ve un mensaje de error de credenciales inválidas")
  public void ve_un_mensaje_de_error_de_credenciales_inválidas() {
    loginPage = new LoginPage();
    Assertions.assertTrue(loginPage.obtenerError().contains("inválidas"), "Debe mostrar mensaje de credenciales inválidas");
  }
}
