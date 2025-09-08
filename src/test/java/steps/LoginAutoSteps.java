package steps;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.loginAutoPage;
import stepdefinitions.Hooks;

public class LoginAutoSteps {
    WebDriver driver = Hooks.driver;
    loginAutoPage loginautoPage = new loginAutoPage(driver);

    public void paginainicio() {
        loginautoPage.irLogin();
    }

    public void ingresarUsarioyPassword(String Correo, String Password) {
        loginautoPage.ingresarUsarioyPassword(Correo, Password);
    }

    public void clicBoton(String boton) {
        loginautoPage.clicBoton(boton);
    }

    public boolean validarMensaje(String sMensaje) {
        return loginautoPage.validarTexto(sMensaje);
    }

    public String obtenerMensajeEmailRequerido(String campo) {
        return loginautoPage.obtenerMensajeRequerido(campo);
    }

//    public String obtenerMensajeEmailRequerido() {
//        return loginautoPage.obtenerMensajeEmailRequerido();
//    }
}
