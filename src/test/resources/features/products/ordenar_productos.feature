#language:es
Característica: Ordenamiento de productos
  Yo como usuario autenticado
  Quiero ordenar el catálogo de productos
  Para encontrar fácilmente los artículos según nombre o precio

  Antecedentes:
    Dado que el "standard_user" está autenticado y se encuentra en el módulo Productos

  @productos @ordenar_precio_asc
  Escenario: Ordenar productos por precio de menor a mayor
    Cuando ordena los productos por precio de menor a mayor
    Entonces debe ver los productos ordenados por precio de menor a mayor

  @productos @ordenar_precio_desc
  Escenario: Ordenar productos por precio de mayor a menor
    Cuando ordena los productos por precio de mayor a menor
    Entonces debe ver los productos ordenados por precio de mayor a menor

  @productos @ordenar_alfabetico_asc
  Escenario: Ordenar productos alfabéticamente de menor a mayor
    Cuando ordena los productos alfabéticamente de menor a mayor
    Entonces debe ver los productos ordenados alfabéticamente de menor a mayor

  @productos @ordenar_alfabetico_desc
  Escenario: Ordenar productos alfabéticamente de mayor a menor
    Cuando ordena los productos alfabéticamente de mayor a menor
    Entonces debe ver los productos ordenados alfabéticamente de mayor a menor