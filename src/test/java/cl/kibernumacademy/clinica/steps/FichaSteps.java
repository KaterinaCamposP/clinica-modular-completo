package cl.kibernumacademy.clinica.steps;
//import io.cucumber.datatable.DataTable;
import org.junit.jupiter.api.Assertions;

import cl.kibernumacademy.clinica.pages.FichaPage;
import cl.kibernumacademy.clinica.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.Map;



public class FichaSteps {

  LoginPage loginPage;
  FichaPage fichaPage;

  @Given("que el médico está en la página de ficha clínica")
  public void que_el_medico_esta_en_la_pagina_de_ficha_clinica() {
    loginPage = new LoginPage();
    loginPage.abrir();
    loginPage.login("doctor", "password");

    fichaPage = new FichaPage();
  }

  @When("completa los siguientes datos:")
  public void completa_los_siguientes_datos(io.cucumber.datatable.DataTable dataTable) {
    Map<String, String> datos = dataTable.asMap(String.class, String.class);

    String nombre = datos.get("nombre");
    String diagnostico = datos.get("diagnostico");
    int edad = Integer.parseInt(datos.get("edad"));
    String tratamiento = datos.get("tratamiento");

    fichaPage.llenarFicha(nombre, diagnostico, edad, tratamiento);
  }


  @Then("valido que recibe el mensaje de exito {string}")
  public void valido_que_recibe_el_mensaje_de_exito(String mensajeEsperado) {
    String mensajeActual = fichaPage.obtenerError(); //
    Assertions.assertEquals(mensajeEsperado, mensajeActual);
  }
}
