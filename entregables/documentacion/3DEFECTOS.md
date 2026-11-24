# Reporte de Defectos - Inventario QA

Este documento recopila los defectos encontrados durante la ejecución de las pruebas automatizadas y exploratorias en la instancia de la aplicación "Inventario QA".



## DEF-01: Desajuste de precisión decimal en el subtotal del checkout al sumar productos de menor y mayor precio



- **ID:** DEF-01

- **Título:** Desajuste de precisión decimal en el subtotal del checkout al sumar productos de menor y mayor precio

- **Severidad:** Media

- **Módulo:** Checkout / Resumen de Compra (Interfaz Web)

- **Ambiente:** QA (`-Denvironment=qa`), Navegador Google Chrome (`-Dheadless.mode=false`), Suite Serenity BDD / Screenplay / Cucumber

- **Evidencia:** Captura de pantalla de *Checkout: Overview* mostrando `Item total: $57.980000000000004`, `Tax: $4.64`, `Total: $62.62` y log de fallo en `CheckoutSteps.debeValidarQueSubtotalMasImpuestoSeaIgualAlTotal` (`Expected: is <true> but: was <false>`).

- **Prueba que lo detecta:**



### WEB - Compra dinámica y validación de totales y confirmación

```bash

mvn clean verify "-Denvironment=qa" "-Dtags=@compra_dinamica" "-Dheadless.mode=false"

```



### Descripción:



Al seleccionar dinámicamente los productos de menor y mayor precio del catálogo (`Sauce Labs Onesie` por `$7.99` y `Sauce Labs Fleece Jacket` por `$49.99`) y avanzar hasta la vista *Checkout: Overview*, el campo `Item total` renderiza un valor con residuo de punto flotante (`$57.980000000000004`) en lugar del valor monetario exacto (`$57.98`). Al validar mediante código la fórmula `Subtotal + Impuesto = Total`, la suma arrojada no coincide exactamente con el total mostrado en pantalla (`$62.62`), provocando el fallo de la aserción.



### Pasos para reproducir:



1. Autenticarse en la aplicación con el usuario `standard_user`.

2. Ordenar el catálogo de productos por precio de menor a mayor (`Price (low to high)`).

3. Identificar y agregar al carrito el producto de menor precio (`$7.99`).

4. Identificar y agregar al carrito el producto de mayor precio (`$49.99`).

5. Abrir el carrito, iniciar el checkout, ingresar los datos solicitados y avanzar a la pantalla *Checkout: Overview*.

6. Evaluar mediante la fórmula implementada en código que `Subtotal + Impuesto = Total`.



### Resultado esperado:



El subtotal (`Item total`) debe reflejar la suma exacta de los productos agregados (`$57.98`), y la fórmula `Subtotal + Impuesto = Total` (`$57.98 + $4.64 = $62.62`) debe cumplirse exactamente (`true`) para permitir continuar y validar la confirmación de la compra.



### Resultado obtenido:



La vista *Checkout: Overview* muestra `Item total: $57.980000000000004`, `Tax: $4.64` y `Total: $62.62`. La validación matemática estricta en código falla (`Expected: is <true> but: was <false>`) debido al residuo decimal en `Item total`.



---------------------------------------------------------------------------------------------



## DEF-02: El flujo permite avanzar a "Checkout: Your Information" con el carrito vacío



- **ID:** DEF-02

- **Título:** El flujo permite avanzar a "Checkout: Your Information" con el carrito vacío

- **Severidad:** Baja

- **Módulo:** Carrito / Checkout (Interfaz Web)

- **Ambiente:** QA (`-Denvironment=qa`), Navegador Google Chrome (`-Dheadless.mode=false`), Suite Serenity BDD / Screenplay / Cucumber

- **Evidencia:** Captura de pantalla del carrito sin productos y de la vista *Checkout: Your Information* tras pulsar el botón de *Checkout* (o log/reporte de ejecución en el entorno QA).

- **Prueba que lo detecta:** Validación de borde sobre el carrito vacío en la vista del carrito (`CartPage` -> `CheckoutPage`).



### Descripción:



Al ingresar a la vista del carrito sin productos agregados (sin ítems en la lista) y presionar el botón de *Checkout*, la aplicación permite navegar hacia la pantalla *Checkout: Your Information* en lugar de restringir el avance cuando no existen artículos por comprar. Desde una perspectiva funcional y de usabilidad, solicitar datos del comprador sin productos en el carrito carece de sentido de negocio y puede generar flujos inconsistentes o confusión en el usuario.



### Pasos para reproducir:



1. Autenticarse en la aplicación con el usuario `standard_user`.

2. Dirigirse al carrito de compras sin haber agregado productos previamente (o tras vaciarlo).

3. Hacer clic en el botón para continuar al proceso de *Checkout*.

4. Observar la pantalla a la que redirige la aplicación.



### Resultado esperado:



Cuando el carrito está vacío, el sistema debería restringir el avance hacia *Checkout: Your Information* (por ejemplo, bloqueando/deshabilitando la acción o mostrando un mensaje informativo/validación que indique que no hay productos en el carrito) para evitar iniciar un proceso de compra sin artículos.



### Resultado actual:



La aplicación permite avanzar sin restricción hacia la vista *Checkout: Your Information* aun cuando el carrito no contiene productos. *(Nota de análisis: validar con producto/negocio si existe regla explícita de bloqueo de carrito vacío, ya que en entornos de práctica/demo el flujo puede no validar este estado por diseño).*