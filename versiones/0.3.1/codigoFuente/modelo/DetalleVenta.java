package codigoFuente.modelo;

public class DetalleVenta {
    //Atributos
    private String idDetalleVenta;
    private String idArticulo;
    private String nombreArticulo;
    private double cantidad;
    private double precioUnitario;
    private double subtotal;
    //Constructor
    public DetalleVenta(String idDetalleVenta, String idArticulo, String nombreArticulo, double cantidad, double precioUnitario) {
        establecerIdDetalleVenta(idDetalleVenta);
        establecerIdArticulo(idArticulo);
        establecerNombreArticulo(nombreArticulo);
        establecerCantidad(cantidad);
        establecerPrecioUnitario(precioUnitario);
        actualizarSubtotal();
    }
    //métodos de acceso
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
    //métodos de asignación
    public void establecerIdDetalleVenta(String idDetalleVenta) {
        this.idDetalleVenta = (idDetalleVenta != null && !idDetalleVenta.trim().isEmpty()) ? idDetalleVenta.trim() : "Sin id";
    }
    public void establecerIdArticulo(String idArticulo) {
        this.idArticulo = (idArticulo != null && !idArticulo.trim().isEmpty()) ? idArticulo.trim() : "Sin id";
    }
    public void establecerNombreArticulo(String nombreArticulo) {
        this.nombreArticulo = (nombreArticulo != null && !nombreArticulo.trim().isEmpty()) ? nombreArticulo.trim() : "Sin nombre";
    }
    public void establecerCantidad(double cantidad) {
        this.cantidad = (cantidad >= 0) ? cantidad : 0;
        actualizarSubtotal();
    }
    public void establecerPrecioUnitario(double precioUnitario) {
        this.precioUnitario = (precioUnitario >= 0) ? precioUnitario : 0;
        actualizarSubtotal();
    }
    //métodos de operación
    public double calcularSubtotal() {
        return cantidad * precioUnitario;
    }
    public void actualizarSubtotal() {
        subtotal = calcularSubtotal();
    }
    public boolean aumentarCantidad(double cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        establecerCantidad(this.cantidad + cantidad);
        return true;
    }
    public boolean disminuirCantidad(double cantidad) {
        if (cantidad <= 0 || cantidad > this.cantidad) {
            return false;
        }
        establecerCantidad(this.cantidad - cantidad);
        return true;
    }
}