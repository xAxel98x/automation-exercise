package stepdefinitions;


import io.cucumber.java.es.Dado;

import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.junit.Assert;
import steps.LoginAutoSteps;

import static org.junit.Assert.assertTrue;


public class LoginStepDefinition {
    LoginAutoSteps Login = new LoginAutoSteps();

    @Dado("que el usuario navega a la página de login")
    public void queMeEncuentroEnLaPaginaWeb() {
        Login.paginainicio();
    }

    @Y("ingreso el {string} y el {string}")
    public void ingresarUsarioyPassword(String Correo, String password) {
        Login.ingresarUsarioyPassword(Correo, password);
    }

    @Y("hace clic en el boton {string}")
    public void haceClicEnElBoton(String boton) {
        Login.clicBoton(boton);
    }

    @Entonces("visualizo el texto {string}")
    public void visualizoElTexto(String sMensaje) {
        Assert.assertTrue(Login.validarMensaje(sMensaje));
    }

    @Entonces("visualizo el mensaje {string} en el {string}")
    public void visualizoElMensaje(String mensajeEsperado, String campo) {
        String mensajeObtenido = Login.obtenerMensajeEmailRequerido(campo);
        System.out.println("Mensaje obtenido: " + mensajeObtenido); // Para depurar
        assertTrue("El mensaje no coincide", mensajeObtenido.contains(mensajeEsperado));
    }
}
