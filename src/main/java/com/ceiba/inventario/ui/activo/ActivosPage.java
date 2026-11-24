package com.ceiba.inventario.ui.activo;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ActivosPage {

    // Campo de búsqueda (Código o nombre)
    public static final Target INPUT_BUSCAR = Target.the("Campo de búsqueda de activos")
            .located(By.cssSelector("[data-testid='filtro-buscar']"));

    // Selector de Ubicación
    public static final Target SELECT_UBICACION = Target.the("Filtro de ubicación")
            .located(By.cssSelector("[data-testid='filtro-ubicacion']"));

    // Selector de Estado
    public static final Target SELECT_ESTADO = Target.the("Filtro de estado")
            .located(By.cssSelector("[data-testid='filtro-estado']"));

    // Botón Buscar
    public static final Target BTN_BUSCAR = Target.the("Botón de aplicar búsqueda")
            .located(By.cssSelector("[data-testid='filtro-aplicar']"));

    // Botón Limpiar filtros
    public static final Target BTN_LIMPIAR = Target.the("Enlace para limpiar filtros")
            .located(By.cssSelector("[data-testid='filtro-limpiar']"));

    // Botón Nuevo activo
    public static final Target BTN_NUEVO_ACTIVO = Target.the("Botón para crear un nuevo activo")
            .located(By.cssSelector("[data-testid='activos-nuevo']"));

    // Tabla de activos
    public static final Target TABLA_ACTIVOS = Target.the("Tabla general de activos")
            .located(By.cssSelector("[data-testid='tabla-activos']"));

    // Metodo dinámico para obtener una fila específica por su ID/Código de activo (ej. fila-ACT-00010)
    public static Target FILA_ACTIVO(String codigoActivo) {
        return Target.the("Fila del activo " + codigoActivo)
                .located(By.cssSelector("[data-testid='fila-" + codigoActivo + "']"));
    }

    // Botón Eliminar dinámico por código del activo
    public static final Target BTN_ELIMINAR_ACTIVO = Target.the("botón eliminar del activo {0}")
            .locatedBy("[data-testid='eliminar-{0}']");

    public static final Target DIALOGO_ELIMINAR =
            Target.the("diálogo de confirmación de eliminación").locatedBy("[data-testid='dialogo-eliminar']");

    public static final Target BTN_CANCELAR_ELIMINACION =
            Target.the("botón cancelar eliminación").locatedBy("[data-testid='dialogo-eliminar-cancelar']");

    public static final Target BTN_CONFIRMAR_ELIMINACION =
            Target.the("botón confirmar eliminación").locatedBy("[data-testid='dialogo-eliminar-confirmar']");
    // Editar
    public static final Target BTN_EDITAR_ACTIVO = Target.the("enlace editar del activo {0}").locatedBy("[data-testid='editar-{0}']");

    private ActivosPage() {
    }
}