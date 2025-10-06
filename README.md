# Validación de Historias de Usuario Clínicas con Cucumber y BDD

## Objetivo
Diseñar, estructurar y desarrollar un proyecto de automatización de pruebas funcionales utilizando Java, Cucumber, Selenium WebDriver y Maven. 
Enfoque BDD mediante la redacción de historias de usuario en lenguaje Gherkin, integrando múltiples escenarios, datos parametrizados, Tags y Hooks. 
Asimismo, la aplicación de buenas prácticas de automatización como el uso del patrón Page Object Model y WebDriverManager, junto con la generación de reportes y documentación clara.

## Contexto
Conceptos aprendidos sobre BDD con Java y Cucumber, simulando el proceso de automatización de historias de usuario en un sistema de gestión clínica. 
Se crearan pruebas a nivel funcional para validar flujos críticos como login de médicos, carga de fichas clínicas, y validación de reglas de negocio.

## Página a testear y Credenciales
URL: https://clinica-modular.netlify.app/
Usuario válido: `doctor `, Contraseña: `password`

## Descripción

### 1. Proyecto Maven funcional que contiene:
- Archivos .feature bien redactados usando Gherkin.
- Steps implementados con Java y Selenium WebDriver.
- Uso correcto de Tags para filtrar pruebas.
- Hooks para inicialización, cierre y manejo de errores.
- Escenarios con datos parametrizados y tablas.
- Reporte en formato JSON o HTML.
- Documentación breve de cómo ejecutar las pruebas.

### 2. Requisitos funcionales

#### a) Historia de usuario 1 – inicio de sesión de médico
- Validar login con credenciales válidas.
- Validar mensaje de error con credenciales inválidas.

#### b) Historia de usuario 2 – Carga de ficha clínica

- Ingresar nombre, diagnostico, edad y tratamiento.
- Mostrar mensajes de confirmación.

#### c) Historia de usuario 3 – Validación de reglas clínicas

- Si la edad es menor de 12, diagnostico debe ser “Pediátrico”.
- Si no se completa el tratamiento, no se puede guardar.

### 3. Puntos Clave
- Redacción de Features con Gherkin
- Implementación de Steps con Java + Selenium
- Uso de Tags (@login, @ficha, @reglas)
- Uso de Scenario Outline y DataTable
- Implementación de Hooks para iniciar navegador y screenshots
- Generación de reporte de ejecución con Cucumber plugin

### 4. Ejecución
- Ejecuta los tests con Maven:

  ```sh
  mvn clean test
  ```

  ```sh
  mvn "-Dcucumber.filter.tags=@login" test
  ```

  ```sh
  mvn "-Dcucumber.filter.tags=@ficha" test
  ```

  ```sh
  mvn "-Dcucumber.filter.tags=@reglas" test
  ```
**Tecnologias Aplicadas**

- Java 17
- Selenium WebDriver
- JUnit 5
- WebDriverManager
- Maven
- Cucumber
- Gherkin
- JSON Reports
- POM