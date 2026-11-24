#language:es
Característica: Selección dinámica y validación de compra
  Yo como usuario autenticado
  Quiero seleccionar dinámicamente los productos de menor y mayor precio y completar la compra
  Para validar el cálculo de totales y la confirmación de la orden

  Antecedentes:
    Dado que el "standard_user" está autenticado y se encuentra en el módulo Productos

  @flujo1 @compra_dinamica #Aqui simulo que falla la prueba al comparar  57.980000000000004 + 4.64 = 62.620000000000004 vs 62.62 Bug DEF-01 -->entregables/documentacion/DEFECTOS.md
  Escenario: Selección dinámica de menor y mayor precio y validación estricta de compra
    Cuando ordena los productos por precio de menor a mayor
    Y agrega al carrito el producto de menor precio
    Y agrega al carrito el producto de mayor precio
    Y completa el checkout
    Entonces debe validar que subtotal más impuesto sea igual al total
    Y debe validar la confirmación de la compra

  @flujo1 @compra_dinamica_mas_decimales #Aqui simulo que el bug no es bloqueante y continuan las pruebas hasta la confirmacion de la compra
  Escenario: Selección dinámica de menor y mayor precio tolerando decimales hasta la confirmación
    Cuando ordena los productos por precio de menor a mayor
    Y agrega al carrito el producto de menor precio
    Y agrega al carrito el producto de mayor precio
    Y completa el checkout
    Entonces debe validar que subtotal más impuesto sea igual al total tolerando decimales
    Y debe validar la confirmación de la compra