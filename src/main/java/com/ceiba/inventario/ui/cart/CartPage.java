package com.ceiba.inventario.ui.cart;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CartPage extends PageObject {

    public static final Target LNK_CARRITO = Target
            .the("ícono del carrito en cabecera")
            .located(By.cssSelector("[data-test='shopping-cart-link'], .shopping_cart_link"));


    public static final Target CONTENEDOR_CARRITO = Target
            .the("contenedor principal del carrito")
            .located(By.cssSelector(
                    "[data-test='cart-contents-container'], #cart_contents_container, .cart_contents_container"
            ));

    public static final Target ITEMS_CARRITO = Target
            .the("ítems agregados en el carrito")
            .located(By.cssSelector(
                    ".cart_list [data-test='inventory-item'], .cart_item, [data-test='cart-list'] [data-test='inventory-item']"
            ));

    public static final Target NOMBRES_ITEMS_CARRITO = Target
            .the("nombres de los productos en el carrito")
            .located(By.cssSelector(
                    ".cart_item [data-test='inventory-item-name'], .cart_item .inventory_item_name"
            ));

    public static final Target BTN_CHECKOUT = Target
            .the("botón para ir a checkout")
            .located(By.cssSelector(
                    "button[data-test='checkout'], button[data-testid='checkout'], #checkout, .checkout_button"
            ));


    // En CartPage.java
    public static final Target BADGE_CARRITO = Target.the("contador de productos en el carrito")
            .locatedBy("[data-test='shopping-cart-badge'], .shopping_cart_badge");

    public static final Target LINK_CARRITO = Target.the("enlace al carrito de compras")
            .locatedBy("[data-test='shopping-cart-link'], .shopping_cart_link");

}