package com.ceiba.inventario.ui.home;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class MenuPrincipal extends PageObject {

    public static final Target BTN_MENU_HAMBURGUESA = Target
            .the("botón del menú hamburguesa")
            .located(By.cssSelector(
                    "#react-burger-menu-btn, [data-test='open-menu'], .bm-burger-button button"
            ));

    public static final Target MENU_ALL_ITEMS = Target
            .the("opción de todos los ítems / productos en el menú")
            .located(By.cssSelector(
                    "#inventory_sidebar_link, [data-test='inventory-sidebar-link']"
            ));

    public static final Target MENU_DYNAMIC_CATALOG = Target
            .the("opción de catálogo dinámico en el menú")
            .located(By.cssSelector(
                    "#dynamic_catalog_sidebar_link, [data-test='dynamic-catalog-sidebar-link']"
            ));

    public static final Target MENU_LOGOUT = Target
            .the("opción cerrar sesión en el menú")
            .located(By.cssSelector(
                    "#logout_sidebar_link, [data-test='logout-sidebar-link']"
            ));

    public static final Target MENU_RESET_APP_STATE = Target
            .the("opción reiniciar estado de la aplicación en el menú")
            .located(By.cssSelector(
                    "#reset_sidebar_link, [data-test='reset-sidebar-link']"
            ));

    private MenuPrincipal() {
    }
}