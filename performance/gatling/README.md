# Pruebas de Performance — Restful Booker (GET /booking)
Modulo de pruebas de carga sobre el endpoint GET /booking de Restful Booker, implementado con Java, Maven y Gatling.
## Tecnologías
- Java: 21

- Maven: 3.9+

- Gatling: 3.15.1



## Alcance de la Prueba de Carga
- Endpoint: GET /booking

- Warm-up: Peticion previa para despertar el servicio antes de medir latencias

- Usuarios virtuales: 10 VUs

- Ramp-up: 30 segundos

- Duracion: 2 minutos



## Requisitos
- Java JDK 21

- Maven 3.9 o superior
Verificar instalacion:
```bash

java -version

mvn -version

```



## Ejecución

Ubicarse en performance/gatling y ejecutar:
``` bash
mvn gatling:test -Dgatling.simulationClass=restfulbooker.simulations.load.GetBookingLoadSimulation
```

Si necesitas sobrescribir la URL base del servicio:

```bash
mvn gatling:test -Dapi.baseUrl=https://restful-booker.herokuapp.com
```
## Evidencia nuevas ejecuciones locales 
target/gatling/getbookingloadsimulation-20261124160215086/index.html

(opcional) evidencia  durante el desarrollo-->entregables/evidencias de ejecucion local/performance/evidencia GetBookingLoadSimulation .zip

Los reportes HTML generados quedan en `target/gatling/`.


## Métricas Analizadas

- Tiempo promedio de respuesta: Promedio de latencia de las peticiones GET /booking

- P90 / P95: Percentiles 90 y 95 de tiempo de respuesta

- Throughput: Peticiones completadas por segundo

- Porcentaje de errores: Proporcion de respuestas fallidas o distintas a 200

- Comportamiento del servicio: Estabilidad de latencias y respuestas durante el ramp-up y los 2 minutos

## ¿Considera que el endpoint soporta adecuadamente la carga definida?

Sí, el endpoint GET /booking soporta adecuadamente la carga definida (10 usuarios virtuales con un ramp-up de 30 segundos durante 2 minutos, precedidos por un paso de warm-up).

Justificación técnica:

    Confiabilidad del 100% (0% de errores): De las 1,036 peticiones ejecutadas, todas retornaron estado HTTP 200 OK (0 KO), demostrando que el servicio no presentó saturación, caída de conexiones ni errores del lado del servidor bajo esta concurrencia.

    Latencias bajas y predecibles: El tiempo promedio de respuesta fue de 157 ms, mientras que el P90 (158 ms) y el P95 (180 ms) se mantuvieron prácticamente pegados a la media y con una desviación estándar reducida (32 ms). Esto confirma que la gran mayoría de los usuarios experimenta tiempos de respuesta rápidos y homogéneos, incluso considerando el valor máximo puntual de 641 ms.

    Estabilidad sostenida y buen throughput: Tras eliminar el efecto de arranque en frío (cold start) mediante la petición previa de warm-up, el servicio sostuvo un rendimiento promedio de 6.95 peticiones por segundo (rps) sin degradación progresiva a lo largo de los 2 minutos, ubicando el 100% de las transacciones en el rango óptimo (t < 800 ms).

## arquitectura modular orientada a mantenibilidad y reutilización, manteniendo la simplicidad del DSL de Gatling.

gatling/                                                  # Módulo independiente de pruebas de carga con Gatling (Java 21 + Maven)
├── src/
│   └── test/
│       ├── java/
│       │   └── restfulbooker/                            # Paquete raíz de pruebas de rendimiento sobre Restful Booker
│       │       ├── config/
│       │       │   └── BookingHttpConfig.java            # Configuración HTTP compartida (baseUrl, headers y propiedades del sistema)
│       │       ├── feeders/                              # Proveedores de datos y estrategias de lectura (queue, random, circular)
│       │       │   └── BookingFeeder.java                # Feeder CSV para criterios/parámetros de consulta de reservas
│       │       ├── models/                               # Modelos de dominio que tipan los datos de entrada
│       │       │   └── BookingCriteria.java              # Modelo de criterios de consulta para /booking
│       │       ├── orchestrators/                        # Composición de cadenas de negocio (ChainBuilder) reutilizables
│       │       │   └── BookingOrchestrator.java          # Encadena peticiones/pasos (ej. flujo de consulta de reservas)
│       │       ├── requests/                             # Definiciones HTTP atómicas y validaciones base (status 200)
│       │       │   └── BookingRequests.java              # Peticiones HTTP reutilizables sobre /booking
│       │       ├── scenarios/                            # Escenarios de usuario virtual (duraciones, pausas y composición)
│       │       │   └── BookingScenarios.java             # Escenarios de warm-up y carga continua para /booking
│       │       └── simulations/                          # Simulaciones organizadas por tipo de prueba de rendimiento
│       │           └── load/                             # Pruebas de carga sostenida
│       │               └── GetBookingLoadSimulation.java # Simulación: warm-up, 10 VUs, 30s ramp-up y 2m de duración
│       └── resources/
│           ├── data/                                     # Archivos de datos externos para alimentación de feeders
│           │   └── csv/
│           │       └── bookings/
│           │           └── booking-filters.csv           # Datos CSV de ejemplo (ej. checkin/checkout o parámetros de filtro)
│           ├── gatling.conf                              # Configuración de Gatling (percentiles P90/P95 y reportes)
│           └── logback-test.xml                          # Configuración de logs en consola y archivos
├── README.md                                             # Documentación del módulo y resultados
└── pom.xml                                               # Dependencias de Gatling 3.15.1, Java 21 y gatling-maven-plugin                                    # Dependencias de Gatling 3.15.1, compilación Java 21 y gatling-maven-plugin