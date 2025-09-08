package steps;

import org.openqa.selenium.WebDriver;
import pages.compraPage;
import pages.loginAutoPage;
import stepdefinitions.Hooks;

public class CompraSteps {
    WebDriver driver = Hooks.driver;
    compraPage compra = new compraPage(driver);

    public void clicProducts(String producto) {
        compra.clicProducts(producto);
    }

    public void clicprimerProducto() {
        compra.clicprimerProducto();
    }

    public void agregarCarrito() {
        compra.agregarCarrito();
    }

    public void irAlCarrito() {
        compra.irAlCarrito();
    }


}
