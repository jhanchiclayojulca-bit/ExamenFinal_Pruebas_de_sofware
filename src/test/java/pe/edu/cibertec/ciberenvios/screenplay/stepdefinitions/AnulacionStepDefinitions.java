package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Detalle;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class AnulacionStepDefinitions {

    @When("anula el envío aceptando el diálogo")
    public void anulaElEnvio() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.aceptandoElDialogo());
    }

    @When("intenta anular el envío")
    public void intentaAnularElEnvio() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.sinDialogo());
    }

    @Then("debería ver el mensaje de anulación {string}")
    public void deberiaVerElMensajeDeAnulacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Detalle.mensajeDeAnulacion()).isEqualTo(mensaje)
        );
    }
}
