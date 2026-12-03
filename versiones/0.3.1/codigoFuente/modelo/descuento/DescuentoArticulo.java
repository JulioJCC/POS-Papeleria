package codigoFuente.modelo.descuento;

public class DescuentoArticulo extends Descuento {
    //Atributos
    private String idArticulo;
    //Constructor
    public DescuentoArticulo(String idDescuento, String nombreDescuento, String descripcionDescuento, double porcentajeDescuento, boolean estaActivoDescuento, String idArticulo) {
        super(idDescuento, nombreDescuento, descripcionDescuento, porcentajeDescuento, estaActivoDescuento);
        establecerIdArticulo(idArticulo);
    }
    //métodos de acceso
    public String obtenerIdArticulo() {
        return idArticulo;
    }
    //métodos de asignación
    public void establecerIdArticulo(String idArticulo) {
        this.idArticulo = (idArticulo != null && !idArticulo.trim().isEmpty()) ? idArticulo.trim() : "Sin id";
    }
}
