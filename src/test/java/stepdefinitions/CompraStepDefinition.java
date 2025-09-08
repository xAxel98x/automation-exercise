package stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Y;
import pages.compraPage;
import steps.CompraSteps;

public class CompraStepDefinition {
    CompraSteps Compras = new CompraSteps();

    @Dado("que el usuario seleciona la opción {string}")
    public void queElUsuarioSelecionaLaOpción(String producto) {
        Compras.clicProducts(producto);
    }

    @Cuando("selecciona un producto")
    public void seleccionaUnProducto() {
        Compras.clicprimerProducto();
    }
    @Y("agrego al carrito de compras el producto")
    public void agregoAlCarritoDeComprasElProducto() {
        Compras.agregarCarrito();
    }

    @Y("accede al carrito de compras")
    public void accedeAlCarritoDeCompras() {
        Compras.irAlCarrito();
    }


}
