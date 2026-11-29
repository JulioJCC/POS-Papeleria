package codigoFuente.modelo.descuento;

public abstract class Descuento {
    private String idDescuento;
    private String nombreDescuento;
    private String descripcionDescuento;
    private double porcentajeDescuento;
    private boolean estaActivoDescuento;

    public Descuento(String idDescuento, String nombreDescuento, String descripcionDescuento, double porcentajeDescuento, boolean estaActivoDescuento) {
        this.idDescuento = idDescuento;
        this.nombreDescuento = nombreDescuento;
        this.descripcionDescuento = descripcionDescuento;
        this.porcentajeDescuento = porcentajeDescuento;
        this.estaActivoDescuento = estaActivoDescuento;
    }

    public String obtenerIdDescuento() {
        return idDescuento;
    }
    public String obtenerNombreDescuento() {
        return nombreDescuento;
    }
    public String obtenerDescripcionDescuento() {
        return descripcionDescuento;
    }
    public double obtenerPorcentajeDescuento() {
        return porcentajeDescuento;
    }
    public boolean obtenerEstaActivoDescuento() {
        return estaActivoDescuento;
    }
}
