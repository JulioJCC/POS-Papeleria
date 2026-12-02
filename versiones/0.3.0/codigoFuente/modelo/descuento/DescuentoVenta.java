package codigoFuente.modelo.descuento;

public class DescuentoVenta extends Descuento {
    //Constructor
    public DescuentoVenta(String idDescuento, String nombreDescuento, String descripcionDescuento, double porcentajeDescuento, boolean estaActivoDescuento) {
        super(idDescuento, nombreDescuento, descripcionDescuento, porcentajeDescuento, estaActivoDescuento);
    }
}
