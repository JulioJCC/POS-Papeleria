package codigoFuente.modelo.pago;

public class PagoTarjeta extends Pago {
    //Atributos
    private String numeroDeTarjeta;
    //Constructor
    public PagoTarjeta(String idPago, double importe, String numeroDeTarjeta) {
        super(idPago, importe);
        establecerNumeroDeTarjeta(numeroDeTarjeta);
    }
    //métodos de acceso
    public String obtenerNumeroDeTarjeta() {
        return numeroDeTarjeta;
    }
    //métodos de asignación
    public void establecerNumeroDeTarjeta(String numeroDeTarjeta) {
        this.numeroDeTarjeta = (numeroDeTarjeta != null && !numeroDeTarjeta.trim().isEmpty()) ? numeroDeTarjeta.trim() : "Sin número";
    }
}
