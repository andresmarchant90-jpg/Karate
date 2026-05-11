🚀 API Testing Project - Karate Framework

Este proyecto contiene una suite de pruebas automatizadas para la validación de APIs REST utilizando el framework Karate. Está diseñado siguiendo las mejores prácticas de Data-Driven Testing, separando la lógica de las pruebas de los datos de entrada.

🛠️ Requisitos Previos

Para ejecutar este proyecto, necesitas tener instalado:

Java JDK: 1.8 o superior.

Apache Maven: 3.9.1 o superior.

IDE: IntelliJ IDEA (Recomendado).


📁 Estructura del Proyecto

src/test/java/examples/users/users.feature: Escenarios de prueba escritos en lenguaje Gherkin.

src/test/java/examples/users/*.json: Archivos de datos externos (Expectativas y datos de usuario).

src/test/java/examples/TestRunner.java: Clase motor para la ejecución paralela y generación de reportes.

pom.xml: Configuración de dependencias (Karate, JUnit 5, Cucumber Reporting).

🚀 Ejecución de Pruebas

Puedes ejecutar todas las pruebas desde la terminal con el siguiente comando:

bash: mvn clean test

📊 Reportes

Una vez finalizada la ejecución, el proyecto genera un reporte visual detallado con formato Cucumber. Para visualizarlo:

Navega a la carpeta: target/cucumber-html-reports/

Abre el archivo overview-features.html en cualquier navegador web.

🧪 Escenarios Cubiertos

Consulta de posts: Validación de existencia y de esquema (schema validation).

Creación de recursos: Uso de archivos JSON externos para el cuerpo de las peticiones.

Manejo de errores: Validación de respuestas negativas (ej. 404 Not Found).

Filtrado de datos: Pruebas dinámicas mediante parámetros de consulta (Query Params).




