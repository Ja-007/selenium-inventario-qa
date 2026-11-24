# Uso de IA y Cuestionamientos Técnicos

Durante el desarrollo y documentación de la suite de automatización (Web con Screenplay/Serenity BDD, API con Restful Booker y Performance con Gatling), la inteligencia artificial se utilizó como apoyo técnico y de estructuración, manteniendo siempre el criterio humano para cuestionar sugerencias, validar comportamientos reales y tomar decisiones de diseño.

## 1. Estrategia de localizadores y regla de oro para internacionalización

- **Cuestionamiento / criterio aplicado:** Se solicitaron selectores inteligentes basados únicamente en atributos técnicos estables, inmunes a traducciones de idioma y a posiciones fijas en el DOM.
- **Regla de oro para internacionalización en automatización:** Nunca usar `placeholder`, `aria-label`, `title`, `value` de botones ni `text()` en XPath/CSS para localizar elementos. Esos textos o atributos visibles se reservan únicamente para las aserciones (cuando se busca verificar explícitamente que una traducción o mensaje cargó bien), apoyándose en archivos de propiedades por idioma (`messages_es.properties`, `messages_en.properties`).

## 2. Validación de inicio de sesión exitoso en `HomePage`

- **Cuestionamiento / criterio aplicado:** A partir del comportamiento observado tras autenticarse, se cuestionó validar el login exitoso apoyándose únicamente en el elemento `<span class="title" data-test="title">Products</span>`.
- **Decisión técnica:** Dado que un título de vista o encabezado puede cambiar por requerimiento de negocio o contexto de navegación, se propuso tomar como señal más robusta de sesión iniciada la presencia/disponibilidad del enlace de `logout` en el menú lateral (`MenuPrincipal` / `HomePage`).

## 3. Cálculo de totales y tolerancia a discrepancias decimales (`DEF-01`)

- **Cuestionamiento / criterio aplicado:** Al validar en el checkout que `Subtotal + Impuesto = Total`, se revisó el comportamiento de redondeo/decimales en la aplicación frente a una comparación matemática estricta.
- **Decisión técnica:** En lugar de ocultar la diferencia o dar por bueno un fallo silencioso, se documentó el hallazgo en `DEFECTOS.md` (`DEF-01`) y se separaron escenarios/validaciones para contrastar el cálculo con tolerancia controlada de decimales frente a la regla estricta.

## 4. Escenario único con iteración interna frente a `Scenario Outline` en checkout

- **Cuestionamiento / criterio aplicado:** Ante la propuesta de usar un `Scenario Outline` que repetía todo el flujo previo (login, agregar 3 productos, validar contador en `3`, eliminar el más caro, validar contador en `2` y avanzar a checkout) únicamente para probar uno a uno *First Name*, *Last Name* y *Postal Code*, se cuestionó la conveniencia de multiplicar el recorrido completo.
- **Decisión técnica:** Se optó por mantener un `Escenario` enfocado en negocio y resolver la secuencia de campos obligatorios faltantes mediante una estructura iterativa en `ValidarErroresCamposObligatoriosCheckout`, evitando repeticiones costosas y conservando el `.feature` claro y mantenible.

## 5. Aceleración de documentación bajo restricción de tiempo (4 días)

- **Cuestionamiento / criterio aplicado:** Ante una ventana ajustada de 4 días para construir, ejecutar, validar y documentar toda la solución (Web, API, Performance y pipeline), redactar manualmente cada documento desde cero habría restado tiempo valioso a la implementación y las pruebas reales.
- **Decisión técnica:** Se usó la IA como acelerador para estructurar borradores de documentación (planeación, diseño de escenarios, arquitectura, flujo API, defectos, feedback y README), revisando y ajustando cada texto con criterio técnico propio para que reflejara fielmente lo construido y validado en el proyecto.

## Buenas prácticas aplicadas al trabajar con IA

- **Contrastar siempre contra el código y el entorno real:** Verificar paquetes, selectores, respuestas HTTP y métricas reales en lugar de aceptar respuestas teóricas sin comprobar.
- **Mantener el control de las decisiones de negocio y QA:** Usar la IA para acelerar redacción, organización o exploración de alternativas, pero definir desde QA qué riesgos, validaciones y criterios son válidos para el producto.