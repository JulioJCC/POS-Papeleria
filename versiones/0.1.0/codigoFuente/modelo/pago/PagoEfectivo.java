package codigoFuente.modelo.pago;

public class PagoEfectivo extends Pago {
    private double cantidadRecibida;
    private double cambio;

    public PagoEfectivo(String idPago, double importe, double cantidadRecibida, double cambio) {
        super(idPago, importe);
        this.cantidadRecibida = cantidadRecibida;
        this.cambio = cambio;
    }

    public double obtenerCantidadRecibida() {
        return cantidadRecibida;
    }
    public double obtenerCambio() {
        return cambio;
    }
}
