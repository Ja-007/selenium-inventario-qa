package com.ceiba.inventario.models.formularios.activo;

public enum ActivoDemo {

    TABLETA_BOGOTA(
            1,
            "ACT-00001",
            "Tableta 1",
            "Cómputo",
            1,
            "Almacén Bogotá",
            "ACTIVO",
            10971000.00,
            "2020-01-04"
    ),

    TORRE_ESCRITORIO_NORTE(
            5,
            "ACT-00005",
            "Torre de escritorio 1",
            "Cómputo",
            2,
            "Sede Norte",
            "DE BAJA",
            2225000.00,
            "2023-06-11"
    ),

    ESTANTERIA_NORTE(
            10,
            "ACT-00010",
            "ESTANTERÍA 1",
            "Mobiliario",
            2,
            "Sede Norte",
            "ACTIVO",
            3882000.00,
            "2025-09-30"
    ),
    CANCELAR_ACTIVO(
            42,
            "ACT-00042",
            "Juego de llaves 2",
            "Herramientas",
            1,
            "Sede Occidente",
            "Activo",
            501000.00,
            "2024-10-12"
    ),
    CANCELAR_ACTIVO_2( //Para una segunda prueba corta
            44,
            "ACT-00044",
            "Motocicleta de mensajería 1",
            "Vehículos",
            1,
            "Sede Occidente",
            "Activo",
            157345000.00,
            "2018-08-15"
    ),

    ELIMINAR_ACTIVO(
            43,
            "ACT-00043",
            "Portátil 14 pulgadas 2",
            "Cómputo",
            2,
            "Oficina Principal",
            "Activo",
            1185000.00,
            "2017-05-20"
    ),
    ELIMINAR_ACTIVO_2( //Para una segunda prueba corta
            45,
            "ACT-00045",
            "Silla ergonómica 2",
            "Mobiliario",
            1,
            "Bodega Central",
            "En mantenimiento",
            3712000.00,
            "2020-10-06"
    );

    private final int id;
    private final String codigo;
    private final String nombre;
    private final String categoria;
    private final int ubicacionId;
    private final String ubicacion;
    private final String estado;
    private final double valor;
    private final String fechaCompra;

    ActivoDemo(
            int id,
            String codigo,
            String nombre,
            String categoria,
            int ubicacionId,
            String ubicacion,
            String estado,
            double valor,
            String fechaCompra
    ) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.ubicacionId = ubicacionId;
        this.ubicacion = ubicacion;
        this.estado = estado;
        this.valor = valor;
        this.fechaCompra = fechaCompra;
    }

    public int getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public int getUbicacionId() { return ubicacionId; }
    public String getUbicacion() { return ubicacion; }
    public String getEstado() { return estado; }
    public double getValor() { return valor; }
    public String getFechaCompra() { return fechaCompra; }

    public String getNombreBusquedaTerminoComun() {
        return "Estantería";
    }

    public String getNombreBusquedaMayusculas() {
        return getNombreBusquedaTerminoComun().toUpperCase(
                java.util.Locale.forLanguageTag("es")
        );
    }

    public String getNombreBusquedaMinusculas() {
        return getNombreBusquedaTerminoComun().toLowerCase(
                java.util.Locale.forLanguageTag("es")
        );
    }

    public String getNombreBusquedaSinTilde() {
        return "estanteria";
    }

    public String getFragmentoNombre() {
        return "tanter";
    }

    public String getCodigoInexistente() {
        return "ACT-99999";
    }
}