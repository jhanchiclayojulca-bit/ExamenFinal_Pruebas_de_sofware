package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnularEnvio implements Task {

    private final boolean aceptandoDialogo;

    public AnularEnvio(boolean aceptandoDialogo) {
        this.aceptandoDialogo = aceptandoDialogo;
    }

    /** Envío registrado: aparece el diálogo y se acepta. */
    public static AnularEnvio aceptandoElDialogo() {
        return instrumented(AnularEnvio.class, true);
    }

    /** Envío que no se puede anular: solo aparece el mensaje de error, sin diálogo. */
    public static AnularEnvio sinDialogo() {
        return instrumented(AnularEnvio.class, false);
    }

    @Override
    @Step("{0} intenta anular el envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DetallePage.BTN_ANULAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DetallePage.BTN_ANULAR)
        );
        if (aceptandoDialogo) {
            actor.attemptsTo(AceptarDialogo.deConfirmacion());
        } else {
            actor.attemptsTo(WaitUntil.the(DetallePage.ERR_ANULAR, isVisible()).forNoMoreThan(10).seconds());
        }
    }
}
