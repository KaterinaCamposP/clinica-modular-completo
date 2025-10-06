@reglas
Feature: Validaciones de reglas clínicas

  Background:
    Given que el médico ingreso en la página de ficha clínica
    And el médico ha iniciado sesión correctamente

  Scenario Outline: Validar mensaje según datos ingresados
    When ingresa los datos de "<nombre>" "<diagnostico>" <edad> "<tratamiento>" en la ficha
    Then ve el mensaje "<mensaje>"

    Examples:
      | nombre | diagnostico      | edad | tratamiento | mensaje                                                                 |
      | Pepe   | resfriado común  | 11   | reposo      | Para menores de 12 años, el diagnóstico debe ser "Pediátrico".        |
      | Ana    | Pediátrico       | 11   | reposo      | Ficha registrada con éxito.                                          |
      | Pedro  | gripe            | 12   | reposo      | Ficha registrada con éxito.                                          |
      | Luis   | fractura         | 15   |             | Todos los campos son obligatorios. El tratamiento es obligatorio para guardar la ficha. |