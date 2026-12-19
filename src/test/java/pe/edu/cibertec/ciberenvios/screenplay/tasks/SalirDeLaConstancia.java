package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SalirDeLaConstancia implements Task {

    public static SalirDeLaConstancia haciaElInicio() {
        return instrumented(SalirDeLaConstancia.class);
    }

    @Override
    @Step("{0} sale de la constancia y vuelve al inicio")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ConstanciaPage.BTN_IR_INICIO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(ConstanciaPage.BTN_IR_INICIO),
                WaitUntil.the(InicioPage.INP_CODIGO, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
