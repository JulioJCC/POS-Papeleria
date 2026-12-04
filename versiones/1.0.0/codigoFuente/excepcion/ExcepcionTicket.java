package codigoFuente.excepcion;

public class ExcepcionTicket extends Exception {
    public ExcepcionTicket(String mensaje) {
        super(mensaje);
    }

    public ExcepcionTicket(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
