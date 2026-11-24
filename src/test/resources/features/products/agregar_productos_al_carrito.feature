#language:es
Característica: Selección de productos de menor y mayor precio
  Yo como usuario autenticado
  Quiero agregar al carrito los productos de menor y mayor precio del catálogo
  Para preparar la compra con los artículos extremos del inventario

  Antecedentes:
    Dado que el "standard_user" está autenticado y se encuentra en el módulo Productos

  @productos @agregar_menor_precio
  Escenario: Agregar al carrito el producto de menor precio
    Cuando agrega al carrito el producto de menor precio
    Entonces debe ver el producto de menor precio agregado en el carrito

  @productos @agregar_mayor_precio
  Escenario: Agregar al carrito el producto de mayor precio
    Cuando agrega al carrito el producto de mayor precio
    Entonces debe ver el producto de mayor precio agregado en el carrito

  @productos @agregar_extremos
  Escenario: Agregar al carrito los productos de menor y mayor precio
    Cuando agrega al carrito el producto de menor precio
    Y agrega al carrito el producto de mayor precio
    Entonces debe ver los productos de menor y mayor precio agregados en el carrito