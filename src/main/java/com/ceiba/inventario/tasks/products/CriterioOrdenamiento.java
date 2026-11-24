package com.ceiba.inventario.tasks.products;

/** Define los criterios de ordenamiento del catálogo y su índice de respaldo en el select. */
public enum CriterioOrdenamiento {
    ALFABETICO_ASC("alfabético ascendente", 0),
    ALFABETICO_DESC("alfabético descendente", 1),
    PRECIO_ASC("precio ascendente", 2),
    PRECIO_DESC("precio descendente", 3);

    private final String descripcion;
    private final int indiceEsperadoEnSelect;

    CriterioOrdenamiento(String descripcion, int indiceEsperadoEnSelect) {
        this.descripcion = descripcion;
        this.indiceEsperadoEnSelect = indiceEsperadoEnSelect;
    }

    @Override
    public String toString() {
        return descripcion;
    }

    public int getIndiceEsperadoEnSelect() {
        return indiceEsperadoEnSelect;
    }
}