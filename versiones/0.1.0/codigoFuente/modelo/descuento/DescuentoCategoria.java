package codigoFuente.modelo.descuento;

public class DescuentoCategoria extends Descuento {
    private String idCategoria;

    public DescuentoCategoria(String idDescuento, String nombreDescuento, String descripcionDescuento, double porcentajeDescuento, boolean estaActivoDescuento, String idCategoria) {
        super(idDescuento, nombreDescuento, descripcionDescuento, porcentajeDescuento, estaActivoDescuento);
        this.idCategoria = idCategoria;
    }

    public String obtenerIdCategoria() {
        return idCategoria;
    }
}
