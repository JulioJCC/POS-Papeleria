package codigoFuente.modelo.pago;

public class PagoTransferencia extends Pago {
    //Atributos
    private String numeroReferencia;
    //Constructor
    public PagoTransferencia(String idPago, double importe, String numeroReferencia) {
        super(idPago, importe);
        establecerNumeroReferencia(numeroReferencia);
    }
    //métodos de acceso
    public String obtenerNumeroReferencia() {
        return numeroReferencia;
    }
    //métodos de asignación
    public void establecerNumeroReferencia(String numeroReferencia) {
        this.numeroReferencia = (numeroReferencia != null && !numeroReferencia.trim().isEmpty()) ? numeroReferencia.trim() : "Sin referencia";
    }
}
