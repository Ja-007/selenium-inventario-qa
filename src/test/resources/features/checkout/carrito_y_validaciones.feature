  #language:es
  Característica: Gestión dinámica del carrito y validación de campos obligatorios en checkout
    Yo como usuario autenticado
    Quiero administrar productos en el carrito dinámicamente y validar los datos requeridos del comprador
    Para asegurar la integridad del pedido antes de confirmar la compra

    Antecedentes:
      Dado que el "standard_user" está autenticado y se encuentra en el módulo Productos

    @flujo2 @carrito_validaciones
    Escenario: Agregar 3 productos, eliminar el de mayor precio y validar mensajes de error en checkout
      Cuando agrega 3 productos diferentes al carrito
      Entonces debe validar que el contador del carrito sea 3
      Cuando elimina del carrito el producto de mayor precio
      Entonces debe validar que el contador del carrito sea 2
      Cuando avanza al formulario de checkout
      Entonces debe validar los mensajes de error obligatorios al intentar continuar sin datos completos