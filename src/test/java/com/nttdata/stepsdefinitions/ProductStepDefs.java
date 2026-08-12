package com.nttdata.stepsdefinitions;

import com.nttdata.steps.ProductSteps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProductStepDefs {

    private final ProductSteps productSteps =
            new ProductSteps();

    // Datos definidos en el Scenario Outline
    private String productoActual;
    private int unidadesActuales;

    @And("valido que carguen correctamente los productos en la galeria")
    public void valido_que_carguen_correctamente_los_productos_en_la_galeria() {

        productSteps.validarGaleria();
    }

    @When("agrego {int} del siguiente producto {string}")
    public void agrego_del_siguiente_producto(
            int unidades,
            String producto) {

        productoActual = producto;
        unidadesActuales = unidades;

        System.out.println(
                "[ProductStepDefs] Producto: "
                        + producto
                        + " | Unidades: "
                        + unidades
        );

        productSteps.agregarProducto(
                producto,
                unidades
        );
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void valido_el_carrito_de_compra_actualice_correctamente() {

        productSteps.abrirCarrito();

        productSteps.validarCantidadProducto(
                productoActual,
                unidadesActuales
        );

        System.out.println(
                "[ProductStepDefs] Carrito y cantidad validados correctamente."
        );
    }
}