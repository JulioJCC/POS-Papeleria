package codigoFuente.modelo.descuento;

public class DescuentoArticulo extends Descuento {
    private String idArticulo;

    public DescuentoArticulo(String idDescuento, String nombreDescuento, String descripcionDescuento, double porcentajeDescuento, boolean estaActivoDescuento, String idArticulo) {
        super(idDescuento, nombreDescuento, descripcionDescuento, porcentajeDescuento, estaActivoDescuento);
        this.idArticulo = idArticulo;
    }

    public String obtenerIdArticulo() {
        return idArticulo;
    }
}
