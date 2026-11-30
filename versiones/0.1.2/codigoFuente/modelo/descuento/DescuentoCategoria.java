package codigoFuente.modelo.descuento;

public class DescuentoCategoria extends Descuento {
    //Atributos
    private String idCategoria;
    //Constructor
    public DescuentoCategoria(String idDescuento, String nombreDescuento, String descripcionDescuento, double porcentajeDescuento, boolean estaActivoDescuento, String idCategoria) {
        super(idDescuento, nombreDescuento, descripcionDescuento, porcentajeDescuento, estaActivoDescuento);
        establecerIdCategoria(idCategoria);
    }
    //métodos de acceso
    public String obtenerIdCategoria() {
        return idCategoria;
    }
    //métodos de asignación
    public void establecerIdCategoria(String idCategoria) {
        this.idCategoria = (idCategoria != null && !idCategoria.trim().isEmpty()) ? idCategoria.trim() : "Sin id";
    }
}
