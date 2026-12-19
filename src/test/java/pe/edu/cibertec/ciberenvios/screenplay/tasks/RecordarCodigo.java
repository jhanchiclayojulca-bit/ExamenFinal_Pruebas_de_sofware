package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RecordarCodigo implements Task {

    public static RecordarCodigo delaConstancia() {
        return instrumented(RecordarCodigo.class);
    }

    @Override
    @Step("{0} guarda el código de la constancia")
    public <T extends Actor> void performAs(T actor) {
        String codigo = Text.of(ConstanciaPage.CODIGO).answeredBy(actor);
        actor.remember(RegistrarEnvio.CODIGO_ENVIO, codigo);
    }
}
