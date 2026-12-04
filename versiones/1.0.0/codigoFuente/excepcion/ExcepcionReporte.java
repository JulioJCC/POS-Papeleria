package codigoFuente.excepcion;

public class ExcepcionReporte extends Exception {
    public ExcepcionReporte(String mensaje) {
        super(mensaje);
    }

    public ExcepcionReporte(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}