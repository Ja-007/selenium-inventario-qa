# 4.1 Planeación



## Alcance

- **Pruebas funcionales Web:** Inicio de sesión (exitoso, fallido y suite general), ordenamiento de catálogo (precio ascendente/descendente y alfabético A-Z / Z-A), selección dinámica de productos por precio (menor, mayor y extremos), flujo de compra (`Subtotal + Impuesto = Total`, incluyendo tolerancia al defecto de decimales DEF-01) y gestión dinámica del carrito con validación de campos obligatorios en checkout.

- **Pruebas funcionales API:** Ciclo completo de reservas en Restful Booker (`POST`, `GET`, `PUT`, `DELETE`, validaciones de estado, datos, headers y tiempos de respuesta) y manejo de errores ante IDs inexistentes (`404`).

- **Pruebas de Performance:** Prueba de carga sobre `GET /booking` con Gatling (1 petición de warm-up, 10 VUs, 30s de ramp-up y 2 minutos de duración), analizando Mean, P90, P95, throughput, porcentaje de errores y estabilidad.

- **Fuera de alcance:** Pruebas de seguridad/penetración, pruebas de usabilidad exhaustivas y pruebas de carga prolongada/estrés masivo más allá de la simulación definida para `GET /booking`.



## Objetivo de las Pruebas

Verificar de forma automatizada la integridad funcional de los flujos críticos Web y API, documentar hallazgos y defectos encontrados (como DEF-01), y validar que el endpoint `GET /booking` responda de manera estable y sin errores bajo la carga concurrente definida.



## Tipos de Prueba Considerados

- **Funcionales Web:** Pruebas de humo/independientes (`@login`, `@productos`) y pruebas de flujos de negocio (`@flujo1`, `@flujo2`).

- **Funcionales API:** Pruebas end-to-end del ciclo de vida de recursos y pruebas negativas/de error (`@ciclo_reserva`, `@manejo_errores`, `@restful_booker`).

- **No funcionales (Performance):** Prueba de carga sostenida con Gatling sobre `GET /booking`.



## Riesgos Identificados

- **Inestabilidad o latencia de servicios externos/públicos:** Respuestas lentas o intermitentes en entornos compartidos o públicos que afecten tiempos o resultados de pruebas API y Gatling.

- **Defectos de redondeo/decimales en cálculos:** Discrepancias de centavos en sumas de totales (`DEF-01`) que generen falsos fallos si no se manejan explícitamente.

- **Datos de prueba volátiles o estados compartidos:** Cambios en el catálogo o registros creados/eliminados en la API que impacten aserciones.

- **Acoplamiento o desactualización de scripts:** Cambios en selectores, contratos o parámetros de ejecución que rompan escenarios si no se separan responsabilidades.



## Priorización

1. **Alta (Crítica):** Flujo de compra y cálculo de totales (`@flujo1` / `@compra_dinamica`), gestión de carrito y validaciones de checkout (`@flujo2` / `@carrito_validaciones`), y ciclo completo de reservas en API (`@ciclo_reserva`).

2. **Media:** Login (`@login`), selección de productos por menor/mayor precio (`@agregar_menor_precio`, `@agregar_mayor_precio`, `@agregar_extremos`), manejo de errores 404 en API (`@manejo_errores`) y prueba de carga sobre `GET /booking` con Gatling.

3. **Baja:** Ordenamientos individuales del catálogo (`@ordenar_precio_asc`, `@ordenar_precio_desc`, `@ordenar_alfabetico_asc`, `@ordenar_alfabetico_desc`) como cobertura complementaria.



## Herramientas Seleccionadas

- **Lenguaje y build:** Java 21 y Apache Maven.

- **Automatización Web y API:** Serenity BDD, Cucumber y RestAssured, ejecutadas mediante tags (`mvn clean verify`).

- **Automatización de Performance:** Gatling 3.15.1 con `gatling-maven-plugin` (`mvn gatling:test`).

- **Control de versiones y documentación:** Git / GitHub y documentación en Markdown / texto plano.



## Estrategia de Automatización

- **Diseño modular y por capas:** Separar configuración, peticiones/acciones, orquestación/escenarios y simulaciones para facilitar mantenimiento y reutilización.

- **Ejecución selectiva por tags y parámetros:** Usar tags de Cucumber (`@flujo1`, `@flujo2`, `@login`, `@productos`, `@ciclo_reserva`, `@manejo_errores`, `@restful_booker`) y propiedades como `-Denvironment`, `-Dapi.target`, `-Dheadless.mode` y `-Dgatling.simulationClass`.

- **Trazabilidad y evidencias:** Registrar defectos detectados (como `DEF-01`) y conservar reportes y evidencias de ejecución.



## Criterios de Entrada y Salida

- **Criterios de entrada:**

    - Código fuente compilando con Java 21 y Maven sin errores.

    - Entornos Web y API accesibles y configurados (`-Denvironment=qa`, `-Dapi.target=restfulBooker`, URL base válida).

    - Escenarios, tags y simulaciones configurados y disponibles.

- **Criterios de salida:**

    - Ejecución completa de las suites definidas con reportes generados.

    - Escenarios críticos aprobados (y cualquier discrepancia conocida documentada, como `DEF-01`).

    - En `GET /booking` (Gatling): ejecución completada con 0% de errores, métricas registradas (Mean, P90, P95, throughput, comportamiento) y evaluación técnica documentada.