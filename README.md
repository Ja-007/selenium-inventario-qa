# Selenium QA Technical Test



Suite de automatización de pruebas funcionales (**Web** y **API**) y de **Performance** para Inventario QA y Restful Booker, construida con **Java 21, Maven, Selenium, Serenity BDD, Cucumber, Screenplay Pattern y Gatling**.



## Herramientas utilizadas



- **Lenguaje y build:** Java 21, Apache Maven 3.9+

- **Pruebas Web (UI):** Selenium WebDriver, Serenity BDD, Cucumber, patrón Screenplay

- **Pruebas API:** Serenity BDD / RestAssured, Cucumber, validación de contrato y ciclo CRUD

- **Pruebas de Performance:** Gatling 3.15.1 (`gatling-maven-plugin` 4.21.7).

- **CI/CD:** GitHub Actions (triggers en `push` y `pull_request`, generación de reportes y publicación de artefactos)



## Requisitos



- Java JDK 21

- Apache Maven 3.9+

- Google Chrome (para pruebas Web UI)

- Acceso a internet para la ejecución de pruebas funcionales y de rendimiento



## Instalación



### 1. Obtener o descomprimir el proyecto



Clonar el repositorio o descomprimir `Selenium-inventario-qa.zip` en una ubicación local e ingresar a:



```text

Selenium-inventario-qa/

```



### 2. Abrir el proyecto en el IDE



Abrir la carpeta raíz `Selenium-inventario-qa/` en IntelliJ IDEA (o tu IDE preferido) reconociendo el proyecto Maven principal (`pom.xml`) y el submódulo de rendimiento en `performance/gatling/pom.xml`.



### 3. Instalar dependencias



Desde la carpeta raíz del proyecto:



```bash

mvn clean install

```



Y para el módulo de Gatling:



```bash

cd performance/gatling

mvn clean test-compile

```



## Configuración



- **Entorno y navegador (Web / API):** Configurados en `src/test/resources/serenity.conf`, `src/test/resources/junit-platform.properties` y `src/test/resources/logback-test.xml`, parametrizables mediante propiedades de Maven como `"-Denvironment=qa"`, `"-Dapi.target=restfulBooker"`, `"-Dtags=..."` y `"-Dheadless.mode=false"` (o `"true"` en entornos sin interfaz gráfica). En PowerShell, se recomienda encerrar entre comillas dobles las propiedades `-D...` que contengan puntos (`.`).

- **Performance (Gatling):** Configurado en `performance/gatling/pom.xml` y `performance/gatling/src/test/resources/gatling.conf`, con URL base configurable por propiedad del sistema (`"-Dapi.baseUrl=https://restful-booker.herokuapp.com"`).



## Ejecución



### Ejecución de pruebas Funcionales - Flujo 1: Selección dinámica y validación de compra



1. Ingresar con el usuario `standard_user`.

2. Ordenar el catálogo por `Price (low to high)`.

3. Agregar al carrito el producto de menor precio.

4. Agregar al carrito el producto de mayor precio.

5. Completar el checkout.

6. Validar mediante una fórmula implementada en código que:

   `Subtotal + Impuesto = Total`

7. Validar la confirmación de la compra.



#### WEB - Selección dinámica de menor y mayor precio y validación de compra



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@compra_dinamica" "-Dheadless.mode=false"

```



Valida la selección dinámica de los productos de menor y mayor precio, la finalización del checkout y que subtotal más impuesto sea igual al total, así como la confirmación de la compra.



---



#### WEB - Selección dinámica de menor y mayor precio tolerando error de decimales y validación de compra



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@compra_dinamica_mas_decimales" "-Dheadless.mode=false"

```



Valida la selección dinámica de los productos de menor y mayor precio, la finalización del checkout y que subtotal más impuesto sea igual al total tolerando el error de decimales `DEF-01` (`entregables/documentacion/DEFECTOS.md`), así como la confirmación de la compra.



---



#### WEB - Ejecución de todos los escenarios del Flujo 1



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@flujo1" "-Dheadless.mode=false"

```



Ejecuta todos los escenarios asociados al tag `@flujo1`.



---



### Ejecución de pruebas Funcionales - Flujo 2: Gestión dinámica del carrito y validaciones de checkout



1. Ingresar con el usuario `standard_user`.

2. Agregar 3 productos diferentes al carrito.

3. Validar que el contador del carrito sea 3.

4. Identificar y eliminar el producto de mayor precio.

5. Validar que el contador se actualice a 2.

6. Intentar continuar al checkout sin completar los datos requeridos.

7. Validar el mensaje de error correspondiente.



#### WEB - Agregar 3 productos, eliminar el de mayor precio y validar campos obligatorios



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@carrito_validaciones" "-Dheadless.mode=false"

```



Valida la gestión dinámica del carrito, agregando tres productos diferentes, verificando que el contador sea 3, eliminando el producto de mayor precio y comprobando que el contador se actualice a 2. Además, valida los mensajes de error al intentar avanzar al checkout sin completar los campos obligatorios.



---



#### WEB - Ejecución completa del Flujo 2



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@flujo2" "-Dheadless.mode=false"

```



Ejecuta el escenario completo de gestión dinámica del carrito y validación de campos obligatorios en el checkout.



---



### Pruebas Independientes



Las pruebas pueden ejecutarse de forma independiente mediante tags de Cucumber.



#### WEB - Login Exitoso



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@login_exitoso" "-Dheadless.mode=false"

```



Valida el inicio de sesión exitoso y la visualización del dashboard.



#### WEB - Login Fallido



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@login_fallido" "-Dheadless.mode=false"

```



Valida el inicio de sesión fallido y la visualización del mensaje de error `"Username and password do not match any user in this service"`.



#### WEB - Ejecución de toda la suite de login



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@login" "-Dheadless.mode=false"

```



Ejecuta todos los escenarios asociados al tag `@login`.



---



### Ejecución de pruebas Funcionales - Ordenamiento de Productos



#### WEB - Ordenar por precio de menor a mayor



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@ordenar_precio_asc" "-Dheadless.mode=false"

```



Valida que los productos se ordenen correctamente de menor a mayor precio.



#### WEB - Ordenar por precio de mayor a menor



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@ordenar_precio_desc" "-Dheadless.mode=false"

```



Valida que los productos se ordenen correctamente de mayor a menor precio.



#### WEB - Ordenar alfabéticamente de menor a mayor (A - Z)



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@ordenar_alfabetico_asc" "-Dheadless.mode=false"

```



Valida que los productos se ordenen alfabéticamente de forma ascendente.



#### WEB - Ordenar alfabéticamente de mayor a menor (Z - A)



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@ordenar_alfabetico_desc" "-Dheadless.mode=false"

```



Valida que los productos se ordenen alfabéticamente de forma descendente.



#### WEB - Ejecución de toda la suite de productos



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@productos" "-Dheadless.mode=false"

```



Ejecuta todos los escenarios de ordenamiento asociados al tag `@productos`.



---



### Ejecución de pruebas Funcionales - Selección de Productos por Precio



#### WEB - Agregar al carrito el producto de menor precio



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@agregar_menor_precio" "-Dheadless.mode=false"

```



Valida que se agregue correctamente al carrito el producto de menor precio del catálogo, seleccionado dinámicamente.



#### WEB - Agregar al carrito el producto de mayor precio



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@agregar_mayor_precio" "-Dheadless.mode=false"

```



Valida que se agregue correctamente al carrito el producto de mayor precio del catálogo, seleccionado dinámicamente.



#### WEB - Agregar al carrito los productos de menor y mayor precio



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@agregar_extremos" "-Dheadless.mode=false"

```



Valida que se agreguen correctamente al carrito los productos de menor y mayor precio del catálogo, verificando que ambos productos se encuentren agregados.



#### WEB - Ejecución de toda la suite de selección de productos por precio



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@productos" "-Dheadless.mode=false"

```



Ejecuta todos los escenarios relacionados con la selección y adición de productos al carrito por criterios de precio.



---



### Ejecución de pruebas API - Restful Booker



1. Crear una reserva (`POST`).

2. Validar que la reserva haya sido creada correctamente.

3. Obtener la reserva utilizando el `bookingid` generado (`GET`).

4. Actualizar uno de los datos de la reserva (`PUT`).

5. Consultar nuevamente la reserva y validar la actualización.

6. Eliminar la reserva (`DELETE`).

7. Validar que la reserva ya no esté disponible.



#### API - Ciclo completo de creación, consulta, actualización y eliminación de reserva



```bash

mvn clean verify "-Dapi.target=restfulBooker" "-Dtags=@ciclo_reserva"

```



Valida el ciclo de vida completo de una reserva en Restful Booker: creación, consulta, actualización, verificación de datos, headers, tiempo de respuesta y eliminación. Comprueba los códigos de estado esperados y que los datos de la reserva coincidan con los enviados y posteriormente actualizados.



#### API - Manejo de errores al consultar una reserva inexistente



```bash

mvn clean verify "-Dapi.target=restfulBooker" "-Dtags=@manejo_errores"

```



Valida el manejo de errores al consultar una reserva inexistente (ID `999999999`), verificando que la API responda con código de estado HTTP `404`.



---



#### API - Ejecución de toda la suite Restful Booker



```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@restful_booker"

```



Ejecuta todos los escenarios de API asociados a Restful Booker, incluyendo el ciclo completo de reserva y el manejo de errores.



---



### Ejecución de pruebas de Performance - Gatling (`GET /booking`)



Ubicarse en `performance/gatling` y ejecutar:



```bash

mvn gatling:test "-Dgatling.simulationClass=restfulbooker.simulations.load.GetBookingLoadSimulation"

```



Para sobrescribir la URL base del servicio:



```bash

mvn gatling:test "-Dgatling.simulationClass=restfulbooker.simulations.load.GetBookingLoadSimulation" "-Dapi.baseUrl=https://restful-booker.herokuapp.com"

```



Alcance configurado:

- **Endpoint:** `GET /booking`

- **Warm-up:** 1 petición previa para despertar el servicio antes de medir latencias

- **Usuarios virtuales:** 10 VUs

- **Ramp-up:** 30 segundos

- **Duración:** 2 minutos



---



### Ejecución en Pipeline - GitHub Actions (`.github/workflows/ci.yml`)



El workflow se ejecuta automáticamente en eventos `push` y `pull_request` realizando:

1. Obtención del código (`actions/checkout`).

2. Configuración de Java 21 y caché de Maven (`actions/setup-java`).

3. Ejecución automatizada de pruebas y generación de reportes.

4. Publicación de reportes y evidencias como artefactos del workflow (`actions/upload-artifact`), permitiendo contrastar ejecuciones exitosas y fallidas.



## Generación de reportes



- **Pruebas Web y API (Serenity BDD):** Tras ejecutar `mvn clean verify`, el reporte consolidado se genera en `target/site/serenity/index.html`.

- **Pruebas de Performance (Gatling):** Tras ejecutar `mvn gatling:test`, Gatling genera el reporte HTML interactivo y `simulation.log` dentro de `performance/gatling/target/gatling/`.

- **Documentación y evidencias:** Los documentos técnicos y evidencias se almacenan en `entregables/documentacion/`, `entregables/evidencias de ejecucion local/` y `entregables/evidencias del pipeline/`.



## Resultados



- **Pruebas Funcionales (Web y API):** Cubren los flujos críticos de catálogo, carrito, checkout, validación matemática de totales (`Subtotal + Impuesto = Total`, documentando el hallazgo decimal `DEF-01`), manejo de errores y ciclo CRUD de reservas en Restful Booker.

- **Pruebas de Performance (`GET /booking` — 10 VUs, 30s ramp-up, 2m con warm-up):**

- **Peticiones ejecutadas:** 1,036

- **Tasa de error:** 0% (`0 KO`, 100% HTTP `200 OK`)

- **Latencia media:** 157 ms

- **Percentiles:** P90 en 158 ms y P95 en 180 ms (desviación estándar de 32 ms; pico máximo puntual de 641 ms)

- **Throughput:** ~6.95 req/s sostenidos sin degradación progresiva

- **Conclusión:** El endpoint soporta adecuadamente la carga definida una vez superado el warm-up.



## Decisiones técnicas relevantes



1. **Patrón Screenplay en Web y API:** Facilita la lectura de escenarios en lenguaje de negocio (`tasks`, `questions`, `interactions`, `models`) y desacopla selectores/peticiones de las validaciones.

2. **Módulo independiente para Gatling (`performance/gatling/pom.xml`):** Evita mezclar dependencias ni tiempos de ejecución de pruebas de carga con la suite funcional Web/API, manteniendo un diseño modular (`config`, `requests`, `scenarios`, `simulations/load`, etc.) y el paquete completo especificado en `<simulationClass>`.

3. **Documentación explícita de defectos y ejecuciones en CI/CD:** Se registran hallazgos funcionales (como `DEF-01` por redondeo/decimales) y se conservan artefactos de ejecuciones exitosas y fallidas en GitHub Actions para trazabilidad completa.
