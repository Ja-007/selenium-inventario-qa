package com.ceiba.inventario.ui;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

@DefaultUrl("page:login.page")
public class LoginPage extends PageObject {

    // Solo atributos técnicos: inmunes a traducciones
    public static final Target INPUT_USERNAME = Target
            .the("campo de texto para el nombre de usuario")
            .located(By.cssSelector(
                    "[data-test='username'], [data-testid='username'], #user-name, input[name='user-name']"
            ));

    public static final Target INPUT_PASSWORD = Target
            .the("campo de texto para la contraseña")
            .located(By.cssSelector(
                    "[data-test='password'], [data-testid='password'], #password, input[type='password']"
            ));

    public static final Target BTN_SIGN_IN = Target
            .the("botón de iniciar sesión")
            .located(By.cssSelector(
                    "[data-test='login-button'], [data-testid='login-button'], #login-button, .login-box input[type='submit']"
            ));

    public static final Target LBL_ERROR_MESSAGE = Target
            .the("mensaje de error de inicio de sesión")
            .located(By.cssSelector(
                    "h3[data-test='error'], [data-test='error'], [data-testid='error'], .error-message-container.error h3"
            ));
}