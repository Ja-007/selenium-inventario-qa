package com.ceiba.inventario.ui.home;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class HomePage extends PageObject {

    // Enlace de Logout: prioriza data-test e id técnico (inmune al idioma)
    public static final Target LNK_LOGOUT = Target
            .the("enlace de cerrar sesión")
            .located(By.cssSelector(
                    "[data-test='logout-sidebar-link'], [data-testid='logout-sidebar-link'], #logout_sidebar_link"
            ));

    // Opcional: botón para desplegar el menú lateral si el enlace no es visible de entrada
    public static final Target BTN_BURGER_MENU = Target
            .the("botón del menú lateral")
            .located(By.cssSelector(
                    "#react-burger-menu-btn, [data-test='open-menu'], .bm-burger-button button"
            ));

    // Se conservan por si otro escenario valida elementos específicos de la vista
    public static final Target LBL_USUARIO_LOGUEADO = Target
            .the("etiqueta del usuario logueado")
            .located(By.cssSelector("[data-testid='cabecera-usuario']"));

    public static final Target LBL_ACTIVOS_TITLE = Target
            .the("título principal de Activos")
            .located(By.cssSelector("main h1, [data-test='title']"));

    public static final Target TABLA_ACTIVOS = Target
            .the("tabla principal de activos")
            .located(By.cssSelector("[data-testid='tabla-activos']"));
}