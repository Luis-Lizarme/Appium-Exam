package com.nttdata.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductScreen {

        private final AndroidDriver driver;
        private final WebDriverWait wait;

        private final By BACKPACK = AppiumBy.accessibilityId(
                "Sauce Labs Backpack");

        private final By BOLT_TSHIRT = AppiumBy.accessibilityId(
                "Sauce Labs Bolt - T-Shirt");

        private final By BIKE_LIGHT = AppiumBy.accessibilityId(
                "Sauce Labs Bike Light");

        private final By ADD_TO_CART = AppiumBy.accessibilityId(
                "Tap to add product to cart");

        private final By PLUS = AppiumBy.id(
                "com.saucelabs.mydemoapp.android:id/plusIV");

        private final By CART = AppiumBy.id(
                "com.saucelabs.mydemoapp.android:id/cartIV");

        private final By PRODUCT_QUANTITY = AppiumBy.id(
                "com.saucelabs.mydemoapp.android:id/noTV"
        );

        private static final String APP_PACKAGE =
                "com.saucelabs.mydemoapp.android";

        public ProductScreen(AndroidDriver driver) {
                this.driver = driver;
                this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        }

        private WebElement esperar(By locator) {
                return wait.until(
                        ExpectedConditions.visibilityOfElementLocated(locator));
        }

        private WebElement esperarClick(By locator) {
                return wait.until(
                        ExpectedConditions.elementToBeClickable(locator));
        }

        public void validarGaleria() {
                System.out.println("[ProductScreen] Validando galería...");

                esperar(BACKPACK);

                System.out.println("[ProductScreen] Galería cargada correctamente.");
        }

        private By obtenerProducto(String producto) {
                switch (normalizarNombreProducto(producto)) {
                        case "Sauce Labs Backpack":
                                return BACKPACK;

                        case "Sauce Labs Bolt T-Shirt":
                                return BOLT_TSHIRT;

                        case "Sauce Labs Bike Light":
                                return BIKE_LIGHT;

                        default:
                                throw new IllegalArgumentException(
                                        "Producto no configurado: " + producto);
                }
        }

        private String normalizarNombreProducto(String producto) {
                if ("Sauce Labs Bolt - T-Shirt".equals(producto)) {
                        return "Sauce Labs Bolt T-Shirt";
                }

                return producto;
        }

        private By obtenerTituloProductoEnLista(String producto) {
                return By.xpath(
                        "//android.widget.TextView[@resource-id='"
                                + APP_PACKAGE
                                + ":id/titleTV' and @text=\""
                                + normalizarNombreProducto(producto)
                                + "\"]");
        }

        private By obtenerImagenProductoEnLista(String producto) {
                return By.xpath(
                        "//android.widget.TextView[@resource-id='"
                                + APP_PACKAGE
                                + ":id/titleTV' and @text=\""
                                + normalizarNombreProducto(producto)
                                + "\"]/preceding-sibling::android.widget.ImageView[@resource-id='"
                                + APP_PACKAGE
                                + ":id/productIV']");
        }

        private By obtenerTituloProductoConScroll(String producto) {
                return AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().resourceId(\""
                                + APP_PACKAGE
                                + ":id/scrollView\").scrollable(true))"
                                + ".scrollIntoView(new UiSelector().text(\""
                                + normalizarNombreProducto(producto)
                                + "\"))");
        }

        private void seleccionarProducto(String producto) {
                System.out.println(
                        "[ProductScreen] Seleccionando producto: " + producto);

                By productoLocator = obtenerProducto(producto);
                By tituloLocator = obtenerTituloProductoEnLista(producto);
                By imagenLocator = obtenerImagenProductoEnLista(producto);

                if (driver.findElements(tituloLocator).isEmpty()) {
                        esperar(obtenerTituloProductoConScroll(producto));
                }

                WebElement productoElement;

                if (!driver.findElements(imagenLocator).isEmpty()) {
                        productoElement = esperarClick(imagenLocator);
                } else if (!driver.findElements(productoLocator).isEmpty()) {
                        productoElement = esperar(productoLocator);
                } else {
                        productoElement = esperarClick(tituloLocator);
                }

                productoElement.click();

                esperar(ADD_TO_CART);

                System.out.println(
                        "[ProductScreen] Producto seleccionado correctamente.");
        }

        public void agregarProducto(String producto, int unidades) {
                System.out.println(
                        "[ProductScreen] Agregando "
                                + producto
                                + " | Unidades: "
                                + unidades);

                seleccionarProducto(producto);

                esperarClick(ADD_TO_CART).click();

                for (int i = 1; i < unidades; i++) {
                        esperarClick(PLUS).click();
                }

                System.out.println(
                        "[ProductScreen] Producto agregado correctamente.");
        }

        public void abrirCarrito() {
                System.out.println("[ProductScreen] Abriendo carrito...");

                esperarClick(CART).click();

                System.out.println("[ProductScreen] Carrito abierto correctamente.");
        }

        public void validarCantidadProducto(
                String producto,
                int cantidadEsperada
        ) {

                WebElement cantidadElement = esperar(PRODUCT_QUANTITY);

                int cantidadActual = Integer.parseInt(
                        cantidadElement.getText().trim()
                );

                System.out.println(
                        "[ProductScreen] Producto: " + producto
                                + " | Esperado: " + cantidadEsperada
                                + " | Actual: " + cantidadActual
                );

                if (cantidadActual != cantidadEsperada) {

                        throw new AssertionError(
                                "Cantidad incorrecta | Producto: "
                                        + producto
                                        + " | Esperada: "
                                        + cantidadEsperada
                                        + " | Actual: "
                                        + cantidadActual
                        );
                }

                System.out.println(
                        "[ProductScreen] Cantidad validada correctamente."
                );
        }
}
