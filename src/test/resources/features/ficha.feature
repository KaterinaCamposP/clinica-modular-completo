@ficha
Feature: Carga de ficha clínica

  Scenario: Registro exitoso de paciente
    Given que el médico está en la página de ficha clínica
    When completa los siguientes datos:

      | campo          | valor       |
      | nombre         | sofia       |
      | diagnostico    | fractura    |
      | edad           | 35          |
      | tratamiento    | reposo      |

    Then valido que recibe el mensaje de exito "Ficha registrada con éxito."