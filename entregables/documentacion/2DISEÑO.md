# 4.2 Diseño de escenarios y casos de prueba



## Escenarios y Casos de Prueba — Pruebas Funcionales Web



### Flujo 1: Selección dinámica y validación de compra (`@flujo1`)

- **CP-WEB-01 (Positivo / De Negocio — `@compra_dinamica`):**

    - *Precondición:* Usuario `standard_user` autenticado en el catálogo.

    - *Pasos:* Ordenar por precio ascendente (`Price (low to high)`), agregar dinámicamente el producto de menor precio y el de mayor precio, completar el checkout, validar `Subtotal + Impuesto = Total` y verificar confirmación de compra.

    - *Resultado esperado:* Compra confirmada y ecuación `Subtotal + Impuesto = Total` cumplida.

- **CP-WEB-02 (Positivo / De Negocio con tolerancia — `@compra_dinamica_mas_decimales`):**

    - *Precondición:* Mismo flujo de selección dinámica de menor y mayor precio y checkout.

    - *Pasos:* Ejecutar compra y validar `Subtotal + Impuesto = Total` tolerando discrepancia decimal documentada en `DEF-01` (`entregables/documentacion/DEFECTOS.md`).

    - *Resultado esperado:* Compra confirmada y validación controlada según el criterio de tolerancia definido para `DEF-01`.

- **CP-WEB-03 (Negativo / Regla de Negocio — cálculo estricto sin tolerancia):**

    - *Precondición:* Carrito con productos cuyos valores generen redondeo en subtotal/impuesto.

    - *Pasos:* Comparar `Subtotal + Impuesto` frente a `Total` con igualdad exacta sin tolerancia.

    - *Resultado esperado:* Se evidencia la discrepancia decimal (`DEF-01`) cuando el cálculo no aplica tolerancia.



### Flujo 2: Gestión dinámica del carrito y validaciones de checkout (`@flujo2` / `@carrito_validaciones`)

- **CP-WEB-04 (Positivo / Funcional):**

    - *Precondición:* Usuario `standard_user` autenticado en el catálogo.

    - *Pasos:* Agregar 3 productos diferentes, validar contador del carrito en `3`, identificar y eliminar el producto de mayor precio, y validar que el contador baje a `2`.

    - *Resultado esperado:* Contador actualizado de `3` a `2` y producto de mayor precio removido correctamente.

- **CP-WEB-05 (Negativo / Funcional):**

    - *Precondición:* Carrito con productos agregados y navegación hacia checkout.

    - *Pasos:* Intentar continuar el checkout sin completar campos obligatorios (ej. nombre, apellido o código postal).

    - *Resultado esperado:* Se bloquea el avance y se muestra el mensaje de error de campo obligatorio correspondiente.



### Pruebas Independientes — Autenticación (`@login`)

- **CP-WEB-06 (Positivo / Funcional — `@login_exitoso`):**

    - *Pasos:* Ingresar credenciales válidas y enviar formulario de login.

    - *Resultado esperado:* Acceso concedido y visualización del dashboard/catálogo.

- **CP-WEB-07 (Negativo / Funcional — `@login_fallido`):**

    - *Pasos:* Ingresar usuario o clave inválidos/incorrectos.

    - *Resultado esperado:* Acceso denegado y visualización del mensaje `"Usuario o clave incorrectos"`.



### Pruebas Independientes — Ordenamiento y Selección por Precio (`@productos`)

- **CP-WEB-08 (Positivo / Funcional — `@ordenar_precio_asc`):**

    - *Pasos:* Seleccionar ordenamiento por precio de menor a mayor.

    - *Resultado esperado:* Lista de productos ordenada ascendentemente por precio.

- **CP-WEB-09 (Positivo / Funcional — `@ordenar_precio_desc`):**

    - *Pasos:* Seleccionar ordenamiento por precio de mayor a menor.

    - *Resultado esperado:* Lista de productos ordenada descendentemente por precio.

- **CP-WEB-10 (Positivo / Funcional — `@ordenar_alfabetico_asc`):**

    - *Pasos:* Seleccionar ordenamiento alfabético `A - Z`.

    - *Resultado esperado:* Productos ordenados alfabéticamente de forma ascendente.

- **CP-WEB-11 (Positivo / Funcional — `@ordenar_alfabetico_desc`):**

    - *Pasos:* Seleccionar ordenamiento alfabético `Z - A`.

    - *Resultado esperado:* Productos ordenados alfabéticamente de forma descendente.

- **CP-WEB-12 (Positivo / Funcional — `@agregar_menor_precio`):**

    - *Pasos:* Identificar dinámicamente el producto de menor precio y agregarlo al carrito.

    - *Resultado esperado:* Producto de menor precio agregado y reflejado en el carrito.

- **CP-WEB-13 (Positivo / Funcional — `@agregar_mayor_precio`):**

    - *Pasos:* Identificar dinámicamente el producto de mayor precio y agregarlo al carrito.

    - *Resultado esperado:* Producto de mayor precio agregado y reflejado en el carrito.

- **CP-WEB-14 (Positivo / Funcional — `@agregar_extremos`):**

    - *Pasos:* Agregar al carrito los productos de menor y mayor precio del catálogo.

    - *Resultado esperado:* Ambos productos extremos quedan agregados en el carrito.



---



## Escenarios y Casos de Prueba — Pruebas Funcionales API (`@restful_booker`)



- **CP-API-01 (Positivo / Funcional y De Negocio — `@ciclo_reserva`):**

    - *Pasos:* Crear reserva (`POST`), validar creación, consultar por `bookingid` (`GET`), actualizar datos (`PUT`), reconsultar y verificar actualización, eliminar reserva (`DELETE`) y verificar que ya no esté disponible.

    - *Resultado esperado:* Códigos HTTP esperados en cada operación, consistencia de datos enviados/actualizados, headers válidos y tiempos de respuesta dentro de lo esperado.

- **CP-API-02 (Negativo / Funcional — `@manejo_errores`):**

    - *Pasos:* Consultar una reserva con ID inexistente (`999999999`) mediante `GET`.

    - *Resultado esperado:* Respuesta con código de estado HTTP `404`.

- **CP-API-03 (Negativo / Frontera — actualización o eliminación de ID inexistente o sin autorización):**

    - *Pasos:* Intentar actualizar o eliminar una reserva inexistente o sin token válido.

    - *Resultado esperado:* Respuesta de error HTTP correspondiente (`403`/`404`/`405` según comportamiento del servicio).



---



## Escenarios y Casos de Prueba — Pruebas de Performance (`GET /booking`)



- **CP-PERF-01 (Positivo / Carga sostenida — `GetBookingLoadSimulation`):**

    - *Pasos:* Ejecutar `warm-up` (1 petición previa) seguido de `10 VUs` con `ramp-up` de `30s` durante `2 minutos` sobre `GET /booking`.

    - *Resultado esperado:* `0%` de errores (`0 KO`), métricas registradas (`Mean`, `P90`, `P95`, throughput) y estabilidad sostenida (`t < 800 ms`).

- **CP-PERF-02 (Negativo / Degradación o falla de servicio):**

    - *Pasos:* Ejecutar la simulación ante indisponibilidad, latencia elevada o respuestas distintas a HTTP `200`.

    - *Resultado esperado:* Registro de `KO` / incremento de latencias y detección de falla en el reporte de Gatling.



---



## Datos de Prueba

- **Usuario funcional Web:** `standard_user` (y credenciales válidas/inválidas para pruebas de login).

- **Criterios de catálogo Web:** Precios unitarios de productos (para cálculo dinámico de mínimo, máximo, `Subtotal`, `Impuesto` y `Total`) y datos de formulario de checkout (campos completos vs. campos vacíos).

- **Datos de reserva API (Restful Booker):** Payload de creación de reserva (nombre, apellido, precio total, depósito pagado, fechas de check-in/check-out, necesidades especiales), datos modificados para `PUT` e ID inexistente `999999999` para prueba negativa.

- **Parámetros de Performance:** URL base (`https://restful-booker.herokuapp.com` o `-Dapi.baseUrl`), `1` petición de warm-up, `10 VUs`, `30s` de ramp-up y `2m` de duración.



---



## Casos Prioritarios para Automatización y Justificación



1. **Flujo 1 — Selección dinámica y compra (`@compra_dinamica` / `@compra_dinamica_mas_decimales` / `@flujo1`):**

    - *Justificación:* Cubre el proceso de negocio principal (compra y validación matemática de totales) y exige cálculos dinámicos y comparaciones numéricas propensas a error manual.

2. **Flujo 2 — Gestión del carrito y validaciones de checkout (`@carrito_validaciones` / `@flujo2`):**

    - *Justificación:* Valida mutaciones de estado en el carrito (agregar 3, eliminar el más caro, verificar conteo `2`) y reglas obligatorias de formulario que suelen regresionar en cambios de UI.

3. **Ciclo completo de reserva en API (`@ciclo_reserva`):**

    - *Justificación:* Verifica integridad end-to-end (`POST -> GET -> PUT -> DELETE`) y consistencia de datos/contratos sin depender de la interfaz gráfica, siendo rápido y repetible en regresión.

4. **Manejo de errores en API (`@manejo_errores`):**

    - *Justificación:* Asegura que los casos de error (como ID `999999999` -> `404`) no se pasen por alto frente a los caminos felices.

5. **Login (`@login_exitoso` / `@login_fallido`):**

    - *Justificación:* Es puerta de entrada del sistema y base para otros flujos; automatizarlo da retroalimentación rápida ante fallos de autenticación.

6. **Prueba de carga sobre `GET /booking` (`GetBookingLoadSimulation`):**

    - *Justificación:* Medir latencias (`Mean`, `P90`, `P95`), `throughput` y estabilidad con `10 VUs` durante `2 minutos` de forma manual es poco preciso y propenso a errores; la automatización garantiza repetibilidad y métricas objetivas.



*Los casos individuales de ordenamiento (`@ordenar_*`) y selección aislada de precios (`@agregar_*`) tienen prioridad secundaria porque ya quedan cubiertos de forma combinada en los flujos principales y pueden ejecutarse bajo demanda.*