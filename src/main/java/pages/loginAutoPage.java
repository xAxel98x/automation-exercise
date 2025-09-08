package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class loginAutoPage {
    WebDriver driver;
    private String btnSignup = "//a[normalize-space(.)='Signup / Login']";
    private String correoXpath = "//input[@data-qa='login-email']";
    private String passwordXpath = "//input[@data-qa='login-password']";
    public By btnBotosn = By.xpath("//button[@data-qa='login-button']");
    public By mensajetxt = By.xpath("//li/a[contains(., 'Logged in as')]|//p[normalize-space(text())='Your email or password is incorrect!']");
    public String cbCombo = "//input[@data-qa='%s']";
    public String cbComboError = "//span[@data-qa='%s-error']";

    public loginAutoPage(WebDriver driver) {
        this.driver = driver;
    }

    public void irLogin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        WebElement Signup = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(btnSignup)));
        Signup.click();
    }

    public void ingresarUsarioyPassword(String correo, String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        WebElement inputCorreo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(correoXpath)));
        inputCorreo.clear();
        inputCorreo.sendKeys(correo);
        WebElement inputPassword = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(passwordXpath)));
        inputPassword.clear();
        inputPassword.sendKeys(password);
    }

    public void clicBoton(String Boton) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement boton = wait.until(ExpectedConditions.elementToBeClickable(btnBotosn));
        boton.click();
    }

    public boolean validarTexto(String sMensaje) {
        String textoReal = driver.findElement(mensajetxt).getText();
        return textoReal.equals(sMensaje);
    }

    public String obtenerMensajeRequerido(String dataQa) {
        WebElement input = driver.findElement(By.xpath(String.format(cbCombo, dataQa)));

        try {

            WebElement mensajeElemento = driver.findElement(By.xpath(String.format(cbComboError, dataQa)));
            return mensajeElemento.getText();
        } catch (Exception e) {

            return input.getAttribute("validationMessage");
        }
    }
}
