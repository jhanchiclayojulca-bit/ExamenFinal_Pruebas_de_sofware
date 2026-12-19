package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Constancia;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Detalle;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.SalirDeLaConstancia;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EnviosStepDefinitions {

    @Given("que {actor} ingresó a CiberEnvíos")
    public void ingresoACiberEnvios(Actor actor) {
        actor.attemptsTo(
                AbrirCiberEnvios.enElLogin(),
                IniciarSesion.como("ana", "Cibertec123"),
                WaitUntil.the(InicioPage.SALUDO, isVisible()).forNoMoreThan(15).seconds()
        );
    }

    @When("registra un envío con los siguientes datos")
    public void registraUnEnvio(DataTable tabla) {
        Map<String, String> datos = tabla.asMap(String.class, String.class);
        theActorInTheSpotlight().attemptsTo(RegistrarEnvio.con(datos));
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirUnaConstancia(String monto) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Constancia.monto()).isEqualTo(monto)
        );
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaElEnvioConElCodigoRecibido() {
        String codigo = theActorInTheSpotlight().recall(RegistrarEnvio.CODIGO_ENVIO);
        theActorInTheSpotlight().attemptsTo(
                SalirDeLaConstancia.haciaElInicio(),
                RastrearEnvio.conCodigo(codigo)
        );
    }

    @When("rastrea el envío con el código {string}")
    public void rastreaElEnvioConElCodigo(String codigo) {
        theActorInTheSpotlight().attemptsTo(RastrearEnvio.conCodigo(codigo));
    }

    @Then("el envío debería estar {string}")
    public void elEnvioDeberiaEstar(String estado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetallePage.ESTADO, containsText(estado)).forNoMoreThan(10).seconds(),
                Ensure.that(Detalle.estado()).isEqualTo(estado)
        );
    }

    @Then("el detalle debería mostrar el código de la constancia")
    public void elDetalleDeberiaMostrarElCodigo() {
        String codigo = theActorInTheSpotlight().recall(RegistrarEnvio.CODIGO_ENVIO);
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Detalle.codigo()).isEqualTo(codigo)
        );
    }

    @Then("debería ver el mapa de la ruta")
    public void deberiaVerElMapaDeLaRuta() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetallePage.BLOQUE_MAPA, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Detalle.mapaVisible()).isTrue()
        );
    }
}
