package codigoFuente.modelo.pago;

public abstract class Pago {
    private String idPago;
    private double importe;

    public Pago(String idPago, double importe) {
        this.idPago = idPago;
        this.importe = importe;
    }

    public String obtenerIdPago() {
        return idPago;
    }
    public double obtenerImporte() {
        return importe;
    }
}
