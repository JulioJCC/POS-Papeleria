package codigoFuente.excepcion;

public class ExcepcionProcesamientoVenta extends Exception {
    public ExcepcionProcesamientoVenta(String mensaje) {
        super(mensaje);
    }

    public ExcepcionProcesamientoVenta(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}