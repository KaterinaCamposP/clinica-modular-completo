package cl.kibernumacademy.clinica.steps;

import org.junit.jupiter.api.Assertions;

import cl.kibernumacademy.clinica.hooks.Hooks;
import cl.kibernumacademy.clinica.pages.ReglasPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class ReglasSteps {

    // ReglasPage reglasPage;
    private ReglasPage reglasPage = new ReglasPage(); // Inicialización aquí

    @Given("que el médico ingreso en la página de ficha clínica")
    public void que_el_medico_ingreso_en_la_pagina_de_ficha_clinica() {
        reglasPage.navigateTo();
    }

    @Given("el médico ha iniciado sesión correctamente")
    public void el_medico_ha_iniciado_sesion_correctamente() {
        reglasPage.login("doctor", "password");
    }

    @When("ingresa los datos de {string} {string} {int} {string} en la ficha")
    public void ingresa_los_datos_en_la_ficha(String nombre, String diagnostico, int edad, String tratamiento) {
        System.out.println(
                "Ejecutando paso con datos: " + nombre + ", " + diagnostico + ", " + edad + ", " + tratamiento);
        reglasPage.completarFicha(nombre, diagnostico, edad, tratamiento);
    }

    @Then("^ve el mensaje \"(.+)\"$")
    public void ve_el_mensaje(String mensajeEsperado) {
        String mensajeReal = reglasPage.obtenerMensaje();

        // Debug opcional
        System.out.println("[DEBUG] Esperado: " + mensajeEsperado);
        System.out.println("[DEBUG] Real: " + mensajeReal);

        // Comparación normalizada
        Assertions.assertEquals(
                Hooks.normalizarComparacion(mensajeEsperado),
                Hooks.normalizarComparacion(mensajeReal),
                "El mensaje mostrado no coincide");
    }
}
