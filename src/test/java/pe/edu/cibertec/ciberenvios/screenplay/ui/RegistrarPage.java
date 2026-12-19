package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class RegistrarPage {

    private static Target id(String nombre, String id) {
        return Target.the(nombre).located(AppiumBy.id(id));
    }

    // Paso 1
    public static final Target LBL_PASO = id("etiqueta del paso", "lbl_paso");
    public static final Target SPN_DESTINO = id("lista de destinos", "spn_destino");
    public static final Target INP_PESO = id("campo peso", "inp_peso");
    public static final Target OPC_ESTANDAR = id("servicio estándar", "opc_estandar");
    public static final Target OPC_EXPRES = id("servicio exprés", "opc_expres");
    public static final Target BTN_CONTINUAR = id("botón continuar / pagar", "btn_continuar");

    // Paso 2
    public static final Target INP_DESTINATARIO = id("campo destinatario", "inp_destinatario");
    public static final Target INP_DNI = id("campo DNI", "inp_dni");
    public static final Target INP_CELULAR = id("campo celular", "inp_celular");
    public static final Target OPC_AGENCIA = id("recojo en agencia", "opc_agencia");
    public static final Target OPC_DOMICILIO = id("entrega a domicilio", "opc_domicilio");
    public static final Target INP_DIRECCION = id("campo dirección", "inp_direccion");

    // Paso 3
    public static final Target LBL_RESUMEN_TOTAL = id("total del resumen", "lbl_resumen_total");
    public static final Target INP_CUPON = id("campo cupón", "inp_cupon");
    public static final Target BTN_APLICAR = id("botón aplicar cupón", "btn_aplicar");
    public static final Target LBL_CUPON_APLICADO = id("cupón aplicado", "lbl_cupon_aplicado");
    public static final Target OPC_YAPE = id("pago con Yape", "opc_yape");
    public static final Target OPC_TARJETA = id("pago con tarjeta", "opc_tarjeta");
    public static final Target OPC_EFECTIVO = id("pago en efectivo", "opc_efectivo");

    // Cada ciudad de la lista desplegable
    public static Target ciudad(String nombre) {
        return Target.the("ciudad " + nombre).located(AppiumBy.xpath(
                "//*[@resource-id='edu.pe.cibertec.ciberenvios:id/lbl_spinner_opcion' and @text='" + nombre + "']"));
    }

    public static Target servicio(String nombre) {
        return nombre.toLowerCase().startsWith("ex") ? OPC_EXPRES : OPC_ESTANDAR;
    }

    public static Target entrega(String nombre) {
        return nombre.toLowerCase().contains("domicilio") ? OPC_DOMICILIO : OPC_AGENCIA;
    }

    public static Target pago(String nombre) {
        String n = nombre.toLowerCase();
        if (n.contains("yape")) return OPC_YAPE;
        if (n.contains("tarjeta")) return OPC_TARJETA;
        return OPC_EFECTIVO;
    }
}
