package com.nttdata.steps;

import com.nttdata.screens.AppConfigScreen;
import com.nttdata.screens.ProductScreen;

import io.appium.java_client.android.AndroidDriver;

public class ProductSteps {

    private final ProductScreen productScreen;

    public ProductSteps() {

        AndroidDriver driver =
                AppConfigScreen.getDriver();

        productScreen =
                new ProductScreen(driver);
    }

    public void validarGaleria() {

        productScreen.validarGaleria();
    }

    public void agregarProducto(
            String producto,
            int unidades
    ) {

        System.out.println(
                "[ProductSteps] Producto: "
                        + producto
                        + " | Unidades: "
                        + unidades
        );

        productScreen.agregarProducto(
                producto,
                unidades
        );
    }

    public void abrirCarrito() {

        productScreen.abrirCarrito();

        System.out.println(
                "[ProductSteps] Carrito abierto correctamente."
        );
    }

    public void validarCantidadProducto(
            String producto,
            int unidades
    ) {

        productScreen.validarCantidadProducto(
                producto,
                unidades
        );
    }
}