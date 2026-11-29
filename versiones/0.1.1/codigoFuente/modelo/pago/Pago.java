package codigoFuente.modelo.pago;

public abstract class Pago {
    //Atributos
    private String idPago;
    private double importe;
    //Constructor
    public Pago(String idPago, double importe) {
        establecerIdPago(idPago);
        establecerImporte(importe);
    }
    //métodos de acceso
    public String obtenerIdPago() {
        return idPago;
    }
    public double obtenerImporte() {
        return importe;
    }
    //métodos de asignación
    public void establecerIdPago(String idPago) {
        this.idPago = (idPago != null && !idPago.trim().isEmpty()) ? idPago.trim() : "Sin id";
    }
    public void establecerImporte(double importe) {
        this.importe = (importe >= 0) ? importe : 0;
    }
}
