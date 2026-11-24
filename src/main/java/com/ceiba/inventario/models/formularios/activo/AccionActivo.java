package com.ceiba.inventario.models.formularios.activo;

public enum AccionActivo {
    ELIMINAR("eliminar"),
    EDITAR("editar");

    private final String nombre;

    AccionActivo(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

}
