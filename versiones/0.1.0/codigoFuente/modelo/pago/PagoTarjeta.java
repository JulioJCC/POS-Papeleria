package codigoFuente.modelo.pago;

public class PagoTarjeta extends Pago {
    private String numeroDeTarjeta;

    public PagoTarjeta(String idPago, double importe, String numeroDeTarjeta) {
        super(idPago, importe);
        this.numeroDeTarjeta = numeroDeTarjeta;
    }

    public String obtenerNumeroDeTarjeta() {
        return numeroDeTarjeta;
    }
}
