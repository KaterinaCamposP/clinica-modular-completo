@login
Feature: Login de médico
  Scenario: Login exitoso
    Given el médico abre la página de login
    When ingresa credenciales válidas
    Then accede al registro de ficha clínica
  Scenario: Login fallido
    Given el médico abre la página de login
    When ingresa credenciales inválidas
    Then ve un mensaje de error de credenciales inválidas

 