package codigoFuente.modelo.descuento;

public abstract class Descuento {
    //Atributos
    private String idDescuento;
    private String nombreDescuento;
    private String descripcionDescuento;
    private double porcentajeDescuento;
    private boolean estaActivoDescuento;
    //Constructor
    public Descuento(String idDescuento, String nombreDescuento, String descripcionDescuento, double porcentajeDescuento, boolean estaActivoDescuento) {
        establecerIdDescuento(idDescuento);
        establecerNombreDescuento(nombreDescuento);
        establecerDescripcionDescuento(descripcionDescuento);
        establecerPorcentajeDescuento(porcentajeDescuento);
        establecerEstaActivoDescuento(estaActivoDescuento);
    }
    //métodos de acceso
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
    //métodos de asignación
    public void establecerIdDescuento(String idDescuento) {
        this.idDescuento = (idDescuento != null && !idDescuento.trim().isEmpty()) ? idDescuento.trim() : "Sin id";
    }
    public void establecerNombreDescuento(String nombreDescuento) {
        this.nombreDescuento = (nombreDescuento != null && !nombreDescuento.trim().isEmpty()) ? nombreDescuento.trim() : "Sin nombre";
    }
    public void establecerDescripcionDescuento(String descripcionDescuento) {
        this.descripcionDescuento = (descripcionDescuento != null && !descripcionDescuento.trim().isEmpty()) ? descripcionDescuento.trim() : "Sin descripción";
    }
    public void establecerPorcentajeDescuento(double porcentajeDescuento) {
        this.porcentajeDescuento = (porcentajeDescuento >= 0 && porcentajeDescuento <= 100) ? porcentajeDescuento : 0;
    }
    public void establecerEstaActivoDescuento(boolean estaActivoDescuento) {
        this.estaActivoDescuento = estaActivoDescuento;
    }
    //métodos de operación
    public void cambiarEstadoDescuento() {
        establecerEstaActivoDescuento(!estaActivoDescuento);
    }
}