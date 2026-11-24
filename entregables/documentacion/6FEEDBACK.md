# 4.3.6 Feedback y conclusiones



## 1. ¿Cuál fue el principal riesgo identificado?

El principal riesgo identificado es la **dependencia y variabilidad de servicios o entornos compartidos/externos** (latencia, disponibilidad intermitente o datos volátiles) combinada con **discrepancias en cálculos numéricos/decimales** (como `DEF-01` en `Subtotal + Impuesto = Total`). En entornos compartidos o públicos, una respuesta lenta o un cambio de estado externo puede afectar resultados funcionales y métricas de rendimiento si no se aíslan o controlan adecuadamente; igualmente, no manejar explícitamente reglas de redondeo puede generar falsos fallos o encubrir defectos reales de negocio.



## 2. ¿Qué pruebas considera prioritarias para una regresión?

Para una suite de regresión rápida y de alto valor, las pruebas prioritarias son:

- **Flujo 1 (`@flujo1` / `@compra_dinamica` y `@compra_dinamica_mas_decimales`):** Valida selección dinámica por precio, proceso de checkout, cálculo de `Subtotal + Impuesto = Total` y confirmación de compra.

- **Flujo 2 (`@flujo2` / `@carrito_validaciones`):** Valida mutaciones del carrito (agregar 3 productos, eliminar el de mayor precio, verificar contador en `2`) y bloqueo/mensajes por campos obligatorios en checkout.

- **Autenticación (`@login`):** Verifica login exitoso (`@login_exitoso`) y manejo de credenciales inválidas (`@login_fallido`) como puerta de entrada del sistema.

- **Ciclo API Restful Booker (`@ciclo_reserva` y `@manejo_errores`):** Verifica el flujo completo (`POST`, `GET`, `PUT`, `DELETE`), integridad de datos y respuesta `404` ante IDs inexistentes sin el costo de ejecutar UI.

- **Prueba base de carga (`GetBookingLoadSimulation`):** Permite detectar regresiones de latencia (`Mean`, `P90`, `P95`), `throughput` o errores (`KO`) sobre `GET /booking`.



## 3. ¿Qué pruebas adicionales automatizaría?

- **En Web:** Casos de borde en checkout (formatos inválidos de datos, comportamiento al retroceder/recargar en el carrito, persistencia de sesión y pruebas en modo `headless=true` y `false` en distintos tamaños de pantalla).

- **En API:** Escenarios negativos y de frontera adicionales, como campos faltantes o malformados en `POST`/`PUT`, actualización o eliminación de IDs inexistentes, autenticación inválida/faltante y validación de esquemas/contratos.

- **En Performance (Gatling):** Pruebas de `smoke` (verificación rápida previa a carga), `stress` o picos graduales (`spike`/`ramp`) y flujos combinados de lectura/escritura parametrizados con `feeders` y modelos de datos.



## 4. ¿Qué oportunidades de mejora identifica en la solución desarrollada?

- **Alineación y limpieza de módulos y evidencias:** Evitar clases o feeders sin uso hasta que un escenario los consuma, unificar la ubicación de evidencias (por ejemplo, evitar espacios en nombres de archivo como `evidencia GetBookingLoadSimulation .zip` y mantener logs residuales fuera de la raíz).

- **Estandarización de rutas y comandos:** Asegurar que `<simulationClass>` en `pom.xml` y los comandos documentados coincidan exactamente con los paquetes reorganizados (`restfulbooker.simulations.load.GetBookingLoadSimulation`).

- **Trazabilidad entre documentación y ejecución:** Mantener sincronizados los resultados de ejecuciones locales y de CI/CD con los criterios de aceptación y defectos reportados (`DEF-01`).



## 5. Si estas pruebas fueran llevadas a un proyecto real, ¿qué mejoraría de la estrategia propuesta?

- **Entornos dedicados y datos controlados:** Ejecutar las pruebas funcionales y de rendimiento contra entornos de QA/staging dedicados y estables, con siembra/limpieza controlada de datos de prueba en lugar de depender exclusivamente de datos compartidos o servicios públicos.

- **Umbrales de rendimiento (assertions) en Gatling:** Incorporar aserciones explícitas en las simulaciones (por ejemplo, límites máximos de `P95`, `P99` y porcentaje de error `0%`) para que el pipeline evalúe automáticamente si el rendimiento cumple los SLA/SLO definidos.

- **Integración continua madura (CI/CD):** Separar triggers o frecuencias según el costo de ejecución (pruebas rápidas Web/API en cada `push`/`pull_request` y pruebas de carga/endurance programadas o bajo demanda para no saturar runners), publicando siempre reportes y artefactos.