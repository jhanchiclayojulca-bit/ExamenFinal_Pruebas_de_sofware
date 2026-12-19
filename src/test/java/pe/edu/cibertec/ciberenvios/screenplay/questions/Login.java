package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

public class Login {

    public static Question<String> titulo() {
        return Text.of(LoginPage.TITULO).describedAs("el título del login");
    }

    /** campo: usuario, clave o credenciales */
    public static Question<String> mensaje(String campo) {
        Target target = switch (campo.toLowerCase()) {
            case "usuario" -> LoginPage.ERR_USUARIO;
            case "clave" -> LoginPage.ERR_CLAVE;
            default -> LoginPage.ERR_LOGIN;
        };
        return Text.of(target).describedAs("el mensaje de " + campo);
    }

    public static Target objetivoDelMensaje(String campo) {
        return switch (campo.toLowerCase()) {
            case "usuario" -> LoginPage.ERR_USUARIO;
            case "clave" -> LoginPage.ERR_CLAVE;
            default -> LoginPage.ERR_LOGIN;
        };
    }
}
