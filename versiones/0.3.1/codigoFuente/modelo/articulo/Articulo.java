package codigoFuente.modelo.articulo;

public abstract class Articulo {
    //Atributos
    private String idArticulo;
    private String nombreArticulo;
    private String descripcionArticulo;
    private double precioArticulo;
    private boolean estaActivoArticulo;
    //Constructor
    public Articulo(String idArticulo, String nombreArticulo, String descripcionArticulo, double precioArticulo, boolean estaActivoArticulo) {
        establecerIdArticulo(idArticulo);
        establecerNombreArticulo(nombreArticulo);
        establecerDescripcionArticulo(descripcionArticulo);
        establecerPrecioArticulo(precioArticulo);
        establecerEstaActivoArticulo(estaActivoArticulo);
    }
    //métodos de acceso
    public String obtenerIdArticulo() {
        return idArticulo;
    }
    public String obtenerNombreArticulo() {
        return nombreArticulo;
    }
    public String obtenerDescripcionArticulo() {
        return descripcionArticulo;
    }
    public double obtenerPrecioArticulo() {
        return precioArticulo;
    }
    public boolean obtenerEstaActivoArticulo() {
        return estaActivoArticulo;
    }
    //métodos de asignación
    public void establecerIdArticulo(String idArticulo) {
        this.idArticulo = (idArticulo != null && !idArticulo.trim().isEmpty()) ? idArticulo.trim() : "Sin id";
    }
    public void establecerNombreArticulo(String nombreArticulo) {
        this.nombreArticulo = (nombreArticulo != null && !nombreArticulo.trim().isEmpty()) ? nombreArticulo.trim() : "Sin nombre";
    }
    public void establecerDescripcionArticulo(String descripcionArticulo) {
        this.descripcionArticulo = (descripcionArticulo != null && !descripcionArticulo.trim().isEmpty()) ? descripcionArticulo.trim() : "Sin descripción";
    }
    public void establecerPrecioArticulo(double precioArticulo) {
        this.precioArticulo = (precioArticulo >= 0) ? precioArticulo : 0;
    }
    public void establecerEstaActivoArticulo(boolean estaActivoArticulo) {
        this.estaActivoArticulo = estaActivoArticulo;
    }
    //métodos de operación
    public void cambiarEstadoArticulo() {
        establecerEstaActivoArticulo(!estaActivoArticulo);
    }
}