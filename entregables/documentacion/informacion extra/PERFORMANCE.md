
## arquitectura modular orientada a mantenibilidad y reutilización, manteniendo la simplicidad del DSL de Gatling.
    performance/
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
    └── pom.xml                                               # Dependencias de Gatling 3.15.1, Java 21 y gatling-maven-plugin

