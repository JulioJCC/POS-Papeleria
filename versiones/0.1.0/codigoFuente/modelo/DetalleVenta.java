package codigoFuente.modelo;

public class DetalleVenta {
    private String idDetalleVenta;
    private String idArticulo;
    private String nombreArticulo;
    private double cantidad;
    private double precioUnitario;
    private double subtotal;

    public DetalleVenta(String idDetalleVenta, String idArticulo, String nombreArticulo, double cantidad, double precioUnitario, double subtotal) {
        this.idDetalleVenta = idDetalleVenta;
        this.idArticulo = idArticulo;
        this.nombreArticulo = nombreArticulo;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.subtotal = subtotal;
    }

    public String obtenerIdDetalleVenta() {
        return idDetalleVenta;
    }
    public String obtenerIdArticulo() {
        return idArticulo;
    }
    public String obtenerNombreArticulo() {
        return nombreArticulo;
    }
    public double obtenerCantidad() {
        return cantidad;
    }
    public double obtenerPrecioUnitario() {
        return precioUnitario;
    }
    public double obtenerSubtotal() {
        return subtotal;
    }
}
