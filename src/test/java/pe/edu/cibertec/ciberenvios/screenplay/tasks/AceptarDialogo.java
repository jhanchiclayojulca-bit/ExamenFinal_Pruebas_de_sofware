package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AceptarDialogo implements Task {

    public static AceptarDialogo deConfirmacion() {
        return instrumented(AceptarDialogo.class);
    }

    @Override
    @Step("{0} acepta el diálogo de confirmación")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DetallePage.DIALOGO_ACEPTAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DetallePage.DIALOGO_ACEPTAR)
        );
    }
}
