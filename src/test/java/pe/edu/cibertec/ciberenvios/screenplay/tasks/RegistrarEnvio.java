package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistrarPage;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarEnvio implements Task {

    public static final String CODIGO_ENVIO = "codigoEnvio";

    private final Map<String, String> datos;

    public RegistrarEnvio(Map<String, String> datos) {
        this.datos = datos;
    }

    public static RegistrarEnvio con(Map<String, String> datos) {
        return instrumented(RegistrarEnvio.class, datos);
    }

    @Override
    @Step("{0} registra un envío a #datos")
    public <T extends Actor> void performAs(T actor) {
        // Paso 1: paquete
        actor.attemptsTo(
                WaitUntil.the(InicioPage.BTN_ENVIAR, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(InicioPage.BTN_ENVIAR),
                WaitUntil.the(RegistrarPage.SPN_DESTINO, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(RegistrarPage.SPN_DESTINO),
                WaitUntil.the(RegistrarPage.ciudad(datos.get("destino")), isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistrarPage.ciudad(datos.get("destino"))),
                Enter.theValue(datos.get("peso")).into(RegistrarPage.INP_PESO),
                OcultarTeclado.siEstaVisible(),
                Click.on(RegistrarPage.servicio(datos.get("servicio"))),
                Click.on(RegistrarPage.BTN_CONTINUAR)
        );

        // Paso 2: destinatario
        actor.attemptsTo(
                WaitUntil.the(RegistrarPage.INP_DESTINATARIO, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(datos.get("destinatario")).into(RegistrarPage.INP_DESTINATARIO),
                Enter.theValue(datos.get("dni")).into(RegistrarPage.INP_DNI),
                Enter.theValue(datos.get("celular")).into(RegistrarPage.INP_CELULAR),
                OcultarTeclado.siEstaVisible(),
                Click.on(RegistrarPage.entrega(datos.get("entrega")))
        );
        if (datos.get("entrega").toLowerCase().contains("domicilio")) {
            actor.attemptsTo(
                    WaitUntil.the(RegistrarPage.INP_DIRECCION, isVisible()).forNoMoreThan(10).seconds(),
                    Enter.theValue(datos.get("direccion")).into(RegistrarPage.INP_DIRECCION),
                    OcultarTeclado.siEstaVisible()
            );
        }
        actor.attemptsTo(Click.on(RegistrarPage.BTN_CONTINUAR));

        // Paso 3: pago
        actor.attemptsTo(WaitUntil.the(RegistrarPage.LBL_RESUMEN_TOTAL, isVisible()).forNoMoreThan(10).seconds());
        String cupon = datos.get("cupon");
        if (cupon != null && !cupon.isBlank()) {
            actor.attemptsTo(
                    Enter.theValue(cupon).into(RegistrarPage.INP_CUPON),
                    OcultarTeclado.siEstaVisible(),
                    Click.on(RegistrarPage.BTN_APLICAR),
                    WaitUntil.the(RegistrarPage.LBL_CUPON_APLICADO, isVisible()).forNoMoreThan(10).seconds()
            );
        }
        actor.attemptsTo(
                Click.on(RegistrarPage.pago(datos.get("pago"))),
                Click.on(RegistrarPage.BTN_CONTINUAR),
                AceptarDialogo.deConfirmacion(),
                WaitUntil.the(ConstanciaPage.CODIGO, isVisible()).forNoMoreThan(15).seconds()
        );

        // El código cambia en cada ejecución: se guarda en la memoria del actor
        actor.attemptsTo(RecordarCodigo.delaConstancia());
    }
}
