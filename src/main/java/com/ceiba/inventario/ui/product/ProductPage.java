package com.ceiba.inventario.ui.product;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ProductPage extends PageObject {

    public static final Target CMB_ORDENAMIENTO = Target
            .the("selector de ordenamiento de productos")
            .located(By.cssSelector(
                    "select[data-test='product-sort-container'], select[data-testid='product-sort-container'], .product_sort_container"
            ));

    public static final Target ITEMS_PRODUCTO = Target
            .the("lista de productos en catálogo")
            .located(By.cssSelector(
                    "[data-test='inventory-item'], [data-testid='inventory-item'], .inventory_item"
            ));

    public static final Target NOMBRES_PRODUCTO = Target
            .the("nombres de los productos")
            .located(By.cssSelector(
                    "[data-test='inventory-item-name'], [data-testid='inventory-item-name'], .inventory_item_name"
            ));

    public static final Target PRECIOS_PRODUCTO = Target
            .the("precios de los productos")
            .located(By.cssSelector(
                    "[data-test='inventory-item-price'], [data-testid='inventory-item-price'], .inventory_item_price"
            ));

    // Botón interno dentro de un ítem/tarjeta (se usa con .find(...) o relativo al ítem)
    public static final Target BTN_AGREGAR_PRODUCTO = Target
            .the("botón agregar al carrito del producto")
            .located(By.cssSelector(
                    "button[data-test^='add-to-cart'], button[data-testid^='add-to-cart'], button.btn_inventory"
            ));
}