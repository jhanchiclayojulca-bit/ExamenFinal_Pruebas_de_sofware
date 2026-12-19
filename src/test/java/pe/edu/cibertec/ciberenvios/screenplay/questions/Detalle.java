package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

public class Detalle {

    public static Question<String> estado() {
        return Text.of(DetallePage.ESTADO).describedAs("el estado del envío");
    }

    public static Question<String> codigo() {
        return Text.of(DetallePage.CODIGO).describedAs("el código del detalle");
    }

    public static Question<String> mensajeDeAnulacion() {
        return Text.of(DetallePage.ERR_ANULAR).describedAs("el mensaje de anulación");
    }

    public static Question<Boolean> mapaVisible() {
        return Question.about("el mapa de la ruta visible")
                .answeredBy(actor -> DetallePage.BLOQUE_MAPA.resolveFor(actor).isCurrentlyVisible());
    }
}
