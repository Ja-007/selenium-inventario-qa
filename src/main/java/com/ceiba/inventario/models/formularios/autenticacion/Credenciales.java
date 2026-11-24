package com.ceiba.inventario.models.formularios.autenticacion;

public record Credenciales(
        String nombreUsuario,
        String contrasenia
) {}






















//clase inmutable diseñada para transportar datos con el mínimo código posible
//Elimina la necesidad de escribir manualmente constructores, métodos de acceso (getters), toString(), equals() y hashCode(), ya que el compilador los genera de forma automática.
