package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class compraPage {
    WebDriver driver;
    public String btnProducts = "//a[@href='/products']";
    public By verProducto = By.xpath("(//li/a[contains(@href,'/product_details/1') and contains(text(),'View Product')])[1]");
    public By btnircarrito = By.xpath("//p[@class='text-center']//u[contains(text(),'View Cart')]");
    public By addCarrito = By.xpath("(//button)[2]");
    public By precio = By.xpath("//span[contains(text(), 'Rs. 500')]");

    public compraPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clicProducts(String producto) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        WebElement Productos = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(btnProducts)));
        Productos.click();
    }

    public void clicprimerProducto() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement verproducto = wait.until(ExpectedConditions.elementToBeClickable(verProducto));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", verproducto);
        verproducto.click();
    }

    public void agregarCarrito() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        WebElement buscarprecio =driver.findElement(precio);
        String precioTexto = buscarprecio.getText();
        if (precioTexto.equals("Rs. 500")){
            WebElement agregarCarro = wait.until(ExpectedConditions.elementToBeClickable(addCarrito));
            agregarCarro.click();
        }
    }

    public void irAlCarrito() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement iralCarro = wait.until(ExpectedConditions.elementToBeClickable(btnircarrito));
        iralCarro.click();
    }


}

