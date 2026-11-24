# Arquitectura del Proyecto — ceiba-inventario-qa



El diagrama de árbol que diseñé busca evitar sobrecargar un módulo o carpeta con clases mezcladas de distintos flujos. Por ello adopte la estrategia de dividir por responsabilidad funcional y dominio de negocio (`autenticacion`, `products`, `cart`, `checkout`, `home`, `api`), de modo que el patrón de diseño **Screenplay** quede más claro, legible y escalable, aislando además el módulo de rendimiento con Gatling y centralizando documentación y evidencias.



## Diagrama de árbol comentado



```text

    ceiba-inventario-qa/                                          # Raíz del repositorio de automatización QA (Web, API y Performance)
    
    ├── entregables/                                              # Documentación técnica y evidencias de ejecución
    
    │   ├── documentacion/                                        # Documentos formales del entregable
    
    │   │   ├── informacion extra/                                # Notas complementarias de API y Performance
    
    │   │   │   ├── API.md                                        # Detalle adicional del flujo y validaciones API
    
    │   │   │   └── PERFORMANCE.md                                # Detalle técnico adicional de pruebas de rendimiento
    
    │   │   ├── 1PLANEACION.md                                    # Planeación, alcance, riesgos, estrategia y criterios
    
    │   │   ├── 2DISEÑO.md                                        # Diseño de escenarios, casos de prueba y priorización
    
    │   │   ├── ARQUITECTURA.md                                   # Documento de arquitectura del sistema de pruebas
    
    │   │   ├── DEFECTOS.md                                       # Registro de defectos detectados (ej. DEF-01 de decimales)
    
    │   │   ├── FEEDBACK.md                                       # Retroalimentación, conclusiones y mejoras
    
    │   │   ├── IA.md                                             # Uso y criterios aplicados con asistencia de IA
    
    │   │   └── PIPELINE.md                                       # Diseño y operación del pipeline CI/CD
    
    │   ├── evidencias de ejecucion local/                        # Respaldos de corridas ejecutadas en entorno local
    
    │   │   ├── api/                                              # Evidencias de pruebas API
    
    │   │   ├── performance/                                      # Evidencias de pruebas de carga
    
    │   │   │   └── evidencia GetBookingLoadSimulation .zip       # Paquete de evidencia de la simulación sobre GET /booking
    
    │   │   └── web/                                              # Evidencias de pruebas funcionales Web
    
    │   └── evidencias del pipeline/                              # Evidencias y reportes descargados desde CI/CD
    
    ├── performance/                                              # Módulo independiente de pruebas de performance
    
    │   └── gatling/                                              # Subproyecto Maven con Gatling 3.15.1 y Java 21
    
    │       ├── src/
    
    │       │   └── test/
    
    │       │       ├── java/
    
    │       │       │   └── restfulbooker/                        # Paquete raíz de simulaciones de carga sobre Restful Booker
    
    │       │       │       ├── config/                           # Configuración HTTP compartida y propiedades
    
    │       │       │       │   └── BookingHttpConfig.java        # Base URL, headers y configuración de protocolo HTTP
    
    │       │       │       ├── feeders/                          # Lectura de datos externos para usuarios virtuales
    
    │       │       │       │   └── BookingFeeder.java            # Feeder CSV para parámetros de consulta
    
    │       │       │       ├── models/                           # Estructuras tipadas para datos de consulta/dominio
    
    │       │       │       │   └── BookingCriteria.java          # Modelo de criterios de búsqueda de reservas
    
    │       │       │       ├── orchestrators/                    # Composición de cadenas de pasos reutilizables
    
    │       │       │       │   └── BookingOrchestrator.java      # Orquesta flujos (warm-up y consulta de reservas)
    
    │       │       │       ├── requests/                         # Definiciones HTTP atómicas y aserciones base
    
    │       │       │       │   └── BookingRequests.java          # Peticiones HTTP sobre /booking
    
    │       │       │       ├── scenarios/                        # Escenarios de carga, pausas y bucles
    
    │       │       │       │   └── BookingScenarios.java         # Escenarios de warm-up y carga sostenida
    
    │       │       │       └── simulations/                      # Simulaciones agrupadas por tipo de prueba
    
    │       │       │           └── load/                         # Pruebas de carga sostenida
    
    │       │       │               └── GetBookingLoadSimulation.java # Simulación (warm-up, 10 VUs, 30s ramp-up, 2m)
    
    │       │       └── resources/
    
    │       │           ├── data/                                 # Datasets externos del módulo de rendimiento
    
    │       │           │   └── csv/
    
    │       │           │       └── bookings/
    
    │       │           │           └── booking-filters.csv       # Datos CSV de filtro para reservas
    
    │       │           ├── gatling.conf                          # Configuración de Gatling (percentiles y reportes)
    
    │       │           └── logback-test.xml                      # Configuración de logging durante la simulación
    
    │       ├── README.md                                         # Documentación específica del módulo Gatling
    
    │       └── pom.xml                                           # Dependencias Gatling 3.15.1, Java 21 y plugin Maven
    
    ├── src/                                                      # Código principal y de pruebas funcionales (Web y API)
    
    │   ├── main/
    
    │   │   └── java/
    
    │   │       └── com/
    
    │   │           └── ceiba/
    
    │   │               └── inventario/
    
    │   │                   ├── api/                              # Submódulo de automatización API (Restful Booker)
    
    │   │                   │   ├── interactions/                 # Acciones técnicas de soporte y limpieza (teardown)
    
    │   │                   │   │   ├── AutenticarRestfulBooker.java # Gestión de autenticación/token
    
    │   │                   │   │   └── EliminarReservaApi.java   # Eliminación de reserva (DELETE) para limpieza
    
    │   │                   │   ├── questions/                    # Validaciones específicas de respuestas API
    
    │   │                   │   │   ├── CamposObligatoriosApi.java # Verifica campos requeridos
    
    │   │                   │   │   ├── CodigoEstadoApi.java      # Verifica códigos HTTP (200, 201, 404)
    
    │   │                   │   │   ├── DatosReservaApi.java      # Compara datos enviados/actualizados vs. recibidos
    
    │   │                   │   │   ├── EstructuraReservaApi.java # Valida estructura JSON de la respuesta
    
    │   │                   │   │   ├── HeadersApi.java           # Valida cabeceras HTTP
    
    │   │                   │   │   └── TiempoRespuestaApi.java   # Valida tiempos de respuesta contra umbral
    
    │   │                   │   ├── services/                     # Cliente HTTP hacia el servicio externo
    
    │   │                   │   │   └── RestfulBookerClient.java  # Encapsula llamadas POST, GET, PUT y DELETE
    
    │   │                   │   ├── tasks/                        # Tareas de negocio del ciclo de reservas
    
    │   │                   │   │   ├── ActualizarReservaApi.java # Actualiza reserva (PUT)
    
    │   │                   │   │   ├── ConsultarReservaApi.java  # Consulta reserva por bookingid (GET)
    
    │   │                   │   │   └── CrearReservaApi.java      # Crea reserva (POST) y captura bookingid
    
    │   │                   │   └── utils/                        # Utilidades y datos del flujo API
    
    │   │                   │       ├── ApiConfig.java            # URL base, endpoints, credenciales y umbrales
    
    │   │                   │       └── DatosReservaBuilder.java  # Construye reservaInicial y reservaActualizada
    
    │   │                   ├── interactions/                     # Interacciones UI reutilizables de bajo nivel
    
    │   │                   │   └── EscribirCampo.java              # Escribe valores en campos de formulario con Screenplay
    
    │   │                   ├── models/                           # Modelos de datos del dominio Web
    
    │   │                   │   └── formularios/
    
    │   │                   │       ├── activo/                   # Modelos relacionados con activos
    
    │   │                   │       │   ├── AccionActivo.java
    
    │   │                   │       │   └── ActivoDemo.java
    
    │   │                   │       └── autenticacion/            # Modelos de credenciales de acceso
    
    │   │                   │           ├── Credenciales.java
    
    │   │                   │           └── CredencialesDemo.java
    
    │   │                   ├── questions/                        # Preguntas/aserciones Screenplay divididas por dominio
    
    │   │                   │   ├── api/                          # Validaciones API expuestas en questions
    
    │   │                   │   │   ├── EstructuraReserva.java
    
    │   │                   │   │   └── HeadersRespuesta.java
    
    │   │                   │   ├── autenticacion/                # Validaciones de login y errores de acceso
    
    │   │                   │   │   ├── LoginErrorMessage.java
    
    │   │                   │   │   └── LoginErrorVisible.java
    
    │   │                   │   ├── cart/                       # Validaciones del carrito de compras
    
    │   │                   │   │   ├── ContadorCarrito.java
    
    │   │                   │   │   └── ProductosEnCarrito.java
    
    │   │                   │   ├── checkout/                   # Validaciones de checkout y cálculo de totales
    
    │   │                   │   │   ├── CompraConfirmada.java
    
    │   │   │   │   ├── MensajeErrorCheckout.java
    
    │   │   │   │   ├── TotalesCheckoutConDecimales.java
    
    │   │   │   │   └── TotalesCheckoutValidos.java
    
    │   │   │   ├── home/                       # Validaciones de navegación principal
    
    │   │   │   │   └── MenuVisible.java
    
    │   │   │   └── products/                   # Validaciones de ordenamiento y catálogo
    
    │   │   │       └── ProductosOrdenados.java
    
    │   │                   ├── tasks/                            # Tareas de negocio Screenplay divididas por dominio
    
    │   │                   │   ├── autenticacion/                # Tarea de inicio de sesión
    
    │   │                   │   │   └── HacerLogin.java
    
    │   │                   │   ├── cart/                       # Tareas de navegación a checkout
    
    │   │                   │   │   └── IrACheckout.java
    
    │   │                   │   ├── checkout/                   # Tareas de checkout y validación de campos
    
    │   │                   │   │   ├── CompletarInformacionCheckout.java
    
    │   │                   │   │   ├── FinalizarCheckout.java
    
    │   │                   │   │   ├── IntentarContinuarCheckoutConDatos.java
    
    │   │   │   │   └── ValidarErroresCamposObligatoriosCheckout.java
    
    │   │   │   └── products/                   # Tareas de catálogo, ordenamiento y carrito
    
    │   │                   │       ├── AgregarCantidadProductosAlCarrito.java
    
    │   │                   │       ├── AgregarProductoAlCarrito.java
    
    │   │                   │       ├── CriterioOrdenamiento.java
    
    │   │                   │       ├── EliminarProductoMasCaroDelCarrito.java
    
    │   │                   │       └── OrdenarProductos.java
    
    │   │                   ├── ui/                               # Localizadores y objetos de página (Page Objects / Targets)
    
    │   │                   │   ├── activo/
    
    │   │                   │   │   └── ActivosPage.java
    
    │   │                   │   ├── cart/
    
    │   │                   │   │   └── CartPage.java
    
    │   │                   │   ├── checkout/
    
    │   │                   │   │   └── CheckoutPage.java
    
    │   │                   │   ├── home/
    
    │   │                   │   │   ├── HomePage.java
    
    │   │                   │   │   └── MenuPrincipal.java
    
    │   │                   │   ├── product/
    
    │   │                   │   │   └── ProductPage.java
    
    │   │                   │   └── LoginPage.java
    
    │   │                   ├── utils/                            # Utilidades transversales del proyecto
    
    │   │                   │   └── ConfigUtil.java
    
    │   │                   └── Main.java                         # Clase principal de entrada del paquete base
    
    │   └── test/
    
    │       ├── java/
    
    │       │   └── com/
    
    │       │       └── ceiba/
    
    │       │           └── inventario/
    
    │       │               ├── hooks/                          # Hooks de ciclo de vida de pruebas (setup/teardown)
    
    │       │               │   └── AutomationHooks.java
    
    │       │               ├── runners/                        # Runners de ejecución de suites BDD
    
    │       │               │   └── GlobalIT.java
    
    │       │               ├── steps/                          # Step definitions organizados por dominio
    
    │       │               │   ├── api/
    
    │       │               │   │   └── CicloReservaApiSteps.java
    
    │       │               │   ├── autenticacion/
    
    │       │               │   │   └── IniciarSesionSteps.java
    
    │       │               │   ├── checkout/
    
    │       │               │   │   └── CheckoutSteps.java
    
    │       │               │   ├── comunes/
    
    │       │               │   │   └── AutenticacionSteps.java
    
    │       │               │   └── products/
    
    │       │               │       ├── OrdenarProductosSteps.java
    
    │       │               │       └── ProductosSteps.java
    
    │       │               └── utils/                          # Utilidades auxiliares para pruebas
    
    │       └── resources/
    
    │           ├── data/                                         # Datos de prueba para escenarios funcionales
    
    │           ├── features/                                     # Especificaciones Gherkin divididas por dominio
    
    │           │   ├── api/
    
    │           │   │   └── ciclo_reserva_restful_booker.feature
    
    │           │   ├── autenticacion/
    
    │           │   │   └── iniciar_sesion.feature
    
    │           │   ├── checkout/
    
    │           │   │   ├── carrito_y_validaciones.feature
    
    │           │   │   └── seleccion_dinamica_compra.feature
    
    │           │   └── products/
    
    │           │       ├── agregar_productos_al_carrito.feature
    
    │           │       └── ordenar_productos.feature
    
    │           ├── junit-platform.properties                     # Configuración de JUnit Platform para ejecución de pruebas
    
    │           ├── logback-test.xml                              # Configuración de logs en consola/archivos
    
    │           └── serenity.conf                                 # Configuración de Serenity BDD, entornos y WebDriver
    
    ├── EJECUCION.md                                              # Guía rápida de comandos y ejecución
    
    ├── README.md                                                 # Documentación general del proyecto
    
    ├── jmeter.log                                                # Log generado por ejecución con JMeter
    
    └── pom.xml                                                   # Configuración Maven principal (Web y API)

```



## Decisiones clave de esta arquitectura



1. **División por dominio funcional dentro de Screenplay:** Agrupar `tasks`, `questions`, `ui`, `steps` y `features` por dominio (`autenticacion`, `products`, `cart`, `checkout`, `home`, `api`) evita carpetas gigantes y hace más rápido ubicar dónde vive cada regla o validación.

2. **Separación clara entre UI, API y Performance:** Las pruebas funcionales Web y API conviven en el proyecto Maven principal con Serenity BDD y Cucumber, mientras que Gatling se aísla en `performance/gatling/` con su propio `pom.xml` y Java 21 para no contaminar dependencias ni tiempos de ejecución.

3. **Trazabilidad completa de entregables y evidencias:** La carpeta `entregables/` concentra la documentación formal (`1PLANEACION.md` a `PIPELINE.md` y notas extra) junto con las evidencias locales y del pipeline para auditar cada resultado.