# Diagrama de arbol API


```text

    api/                                      # Módulo de pruebas automatizadas de API sobre Restful Booker
├── interactions/                             # Acciones técnicas de soporte y limpieza (teardown)
│   ├── AutenticarRestfulBooker.java          # Obtiene y gestiona el token de autenticación para operaciones protegidas
│   └── EliminarReservaApi.java               # Ejecuta la eliminación (DELETE) de la reserva creada
├── questions/                                # Validaciones y aserciones reutilizables sobre respuestas HTTP
│   ├── CamposObligatoriosApi.java            # Verifica que los campos requeridos estén presentes en la respuesta
│   ├── CodigoEstadoApi.java                  # Comprueba el código de estado HTTP esperado (200, 201, 404, etc.)
│   ├── DatosReservaApi.java                  # Compara datos enviados o actualizados frente a los recibidos
│   ├── EstructuraReservaApi.java             # Valida el esquema/estructura JSON de la reserva
│   ├── HeadersApi.java                       # Verifica cabeceras HTTP como Content-Type (application/json)
│   └── TiempoRespuestaApi.java               # Valida que la latencia esté dentro del umbral configurado
├── services/                                 # Cliente de comunicación HTTP con el servicio
│   └── RestfulBookerClient.java              # Encapsula llamadas POST, GET, PUT y DELETE hacia Restful Booker
├── tasks/                                    # Acciones principales del flujo de negocio de reservas
│   ├── ActualizarReservaApi.java             # Actualiza datos de una reserva existente mediante PUT
│   ├── ConsultarReservaApi.java              # Consulta una reserva por su bookingid (o ID inexistente) mediante GET
│   └── CrearReservaApi.java                  # Crea una reserva mediante POST y captura el bookingid generado
└── utils/                                    # Utilidades de configuración y construcción de datos de prueba
    ├── ApiConfig.java                        # Centraliza URL base, endpoints, credenciales y umbrales de tiempo
    └── DatosReservaBuilder.java              # Construye los payloads de reserva inicial y reserva actualizada
```

## Resumen rápido

- **¿Qué se prueba?** El `.feature`.

- **¿Con qué configuración y datos?** `utils/` (`ApiConfig`, `DatosReservaBuilder`).

- **¿Cómo habla con la API?** `services/` (`RestfulBookerClient`).

- **¿Qué hace en el flujo?** `tasks/` (crear, consultar, actualizar) e `interactions/` (autenticar, eliminar/limpiar).

- **¿Qué comprueba?** `questions/` (estado, estructura, campos obligatorios, datos, headers y tiempo de respuesta).