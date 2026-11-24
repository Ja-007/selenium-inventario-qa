DOCUMENTACION TECNICA - PIPELINE CI/CD (NUMERAL 4.3.4)

Proyecto: ceiba-inventario-qa (Prueba Tecnica QA - Ceiba)

================================================================================



1. REQUERIMIENTO DE LA PRUEBA (4.3.4 PIPELINE CI/CD)

--------------------------------------------------------------------------------

El enunciado de la prueba solicita crear un pipeline que permita ejecutar

automaticamente las pruebas del proyecto cubriendo:

- Obtener codigo.

- Instalar dependencias.

- Ejecutar pruebas automatizadas.

- Generar reportes.

- Indicar si fue exitoso o fallido.

- Triggers: push y pull request.

- Requerimiento adicional: demostrar mediante evidencia una ejecucion exitosa

  y una ejecucion fallida, y publicar los reportes de prueba en los artefactos

  del pipeline.





2. ARQUITECTURA DE WORKFLOWS Y SEPARACION DE PROPOSITO

--------------------------------------------------------------------------------

El pipeline se divide en dos workflows independientes en `.github/workflows/`

para mantener una separacion limpia entre pruebas funcionales (Web + API) y

pruebas de carga/rendimiento (Gatling):



a) `.github/workflows/ci.yml` (Pruebas Funcionales Web y API - Serenity BDD)

- Proposito: ejecutar las suites funcionales y de API del proyecto raiz

  (`pom.xml`) utilizando Serenity BDD, Cucumber, Selenium WebDriver

  (en modo headless con Google Chrome) y RestAssured bajo el patron

  Screenplay.

- Triggers: `push` y `pull_request` sobre la rama `main`, ademas de

  `workflow_dispatch` con selector de suites/flujos de Ceiba (Web Flujo 1,

  flujo con tolerancia de decimales, Flujo 2, login, productos, API ciclo

  de reserva, manejo de errores y API completo).

- Reportes y artefactos: genera el reporte HTML consolidado de Serenity BDD

  en `target/site/serenity/` y lo publica como artefacto mediante

  `actions/upload-artifact@v4` con `if: always()`, garantizando la

  disponibilidad del reporte tanto en ejecuciones exitosas como en

  ejecuciones fallidas (por ejemplo, al ejecutar el escenario asociado al

  defecto DEF-01).



b) `.github/workflows/performance.yml` (Pruebas de Performance - Gatling)

- Proposito: ejecutar el submodulo independiente de rendimiento ubicado en

  `performance/gatling/pom.xml` (`GetBookingLoadSimulation` sobre

  `GET /booking`), evitando mezclar dependencias ni tiempos de ejecucion de

  carga dentro del flujo funcional cotidiano.

- Ventaja de separacion: al vivir en un archivo propio, no aparecen jobs

  omitidos ("skipped") en las ejecuciones funcionales ni en las de

  performance, y se ejecuta bajo demanda (`workflow_dispatch`) cuando se

  requiere validar rendimiento o generar evidencia de carga.





3. ESTRATEGIA DE CONFIGURACION: ConfigUtil Y ApiConfig

--------------------------------------------------------------------------------

Para que las pruebas corran de forma portable tanto en local como en los

runners de GitHub Actions sin depender de rutas rigidas ni exponer secretos

innecesarios, el proyecto implementa dos clases utilitarias clave:



a) `com.ceiba.inventario.utils.ConfigUtil`

- Funcion: centraliza la lectura de propiedades de configuracion siguiendo

  una cadena de precedencia clara:

    1) Propiedad del sistema JVM (`System.getProperty(propertyName)`, como

       los parametros `-D...` enviados por Maven).

    2) Variable de entorno del sistema operativo (`System.getenv(environmentVariable)`).

    3) Valor por defecto (`getOrDefault`) o excepcion explicita si es

       obligatorio y no existe (`getRequired`).

- Importancia en CI/CD: permite parametrizar la ejecucion desde la linea de

  comandos de Maven o desde variables de entorno del runner sin modificar

  archivos de codigo ni configuracion interna.



b) `com.ceiba.inventario.api.utils.ApiConfig`

- Funcion: resuelve de forma unificada la URL base (`obtenerBaseUrl`),

  credenciales (`usuario`, `password`) y umbral de tiempo de respuesta

  (`umbralRespuestaMs`) para la API objetivo (`api.target`, por defecto

  `restfulBooker`).

- Precedencia de resolucion (`obtenerPropiedad`):

    1) `ConfigUtil.get(clave, envVar)` (propiedades `-D` o variables de

       entorno como `API_RESTFULBOOKER_BASE_URL`,

       `RESTFUL_BOOKER_USER`, `RESTFUL_BOOKER_PASS` o

       `API_RESPONSE_THRESHOLD_MS`).

    2) Configuracion especifica de entorno en Serenity BDD (`serenity.conf`

       a traves de `EnvironmentSpecificConfiguration`).

    3) Valores por defecto seguros (por ejemplo,

       `https://restful-booker.herokuapp.com` y umbral de `3000` ms).

- Importancia en CI/CD: desacopla los tests de API de los detalles del

  entorno, facilita cambiar de ambiente o umbral de latencia entre ejecuciones

  y asegura que el pipeline funcione de inmediato con valores por defecto

  confiables.





4. EVIDENCIAS DE EJECUCION EXITOSA, FALLIDA Y ARTEFACTOS

--------------------------------------------------------------------------------

Para cumplir con el requerimiento adicional del numeral 4.3.4:

- Ejecucion exitosa: corrida en estado `Success` con su reporte de Serenity

  BDD descargado desde los artefactos del workflow.

- Ejecucion fallida: corrida en estado `Failure` (por ejemplo, ejecutando el

  escenario de compra dinamica que evidencia `DEF-01` en la validacion de

  totales) con su reporte de Serenity BDD publicado mediante `if: always()`.

- Respaldo: las capturas de pantalla y los archivos `.zip` de los artefactos

  se conservan en `entregables/evidencias del pipeline/` dentro del

  repositorio.