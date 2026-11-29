package codigoFuente.modelo.articulo;

public abstract class Articulo {
    private String idArticulo;
    private String nombreArticulo;
    private String descripcionArticulo;
    private double precioArticulo;
    private boolean estaActivoArticulo;
    
    public Articulo(String idArticulo, String nombreArticulo, String descripcionArticulo, double precioArticulo, boolean estaActivoArticulo) {
        this.idArticulo = idArticulo;
        this.nombreArticulo = nombreArticulo;
        this.descripcionArticulo = descripcionArticulo;
        this.precioArticulo = precioArticulo;
        this.estaActivoArticulo = estaActivoArticulo;
    }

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
}
