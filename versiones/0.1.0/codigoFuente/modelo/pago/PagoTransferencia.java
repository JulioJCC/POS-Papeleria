package codigoFuente.modelo.pago;

public class PagoTransferencia extends Pago {
    private String numeroReferencia;

    public PagoTransferencia(String idPago, double importe, String numeroReferencia) {
        super(idPago, importe);
        this.numeroReferencia = numeroReferencia;
    }

    public String obtenerNumeroReferencia() {
        return numeroReferencia;
    }
}
