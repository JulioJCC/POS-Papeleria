package codigoFuente.modelo.pago;

public class PagoEfectivo extends Pago {
    //Atributos
    private double cantidadRecibida;
    private double cambio;
    //Constructor
    public PagoEfectivo(String idPago, double importe, double cantidadRecibida, double cambio) {
        super(idPago, importe);
        establecerCantidadRecibida(cantidadRecibida);
        establecerCambio(cambio);
    }
    //métodos de acceso
    public double obtenerCantidadRecibida() {
        return cantidadRecibida;
    }
    public double obtenerCambio() {
        return cambio;
    }
    //métodos de asignación
    public void establecerCantidadRecibida(double cantidadRecibida) {
        this.cantidadRecibida = (cantidadRecibida >= 0) ? cantidadRecibida : 0;
    }
    public void establecerCambio(double cambio) {
        this.cambio = (cambio >= 0) ? cambio : 0;
    }
    //métodos de operación
    public void calcularCambio() {
        establecerCambio(cantidadRecibida - obtenerImporte());
    }
}