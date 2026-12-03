package codigoFuente.excepcion.repositorio;

public class ExcepcionEscrituraRepositorio extends Exception {
    public ExcepcionEscrituraRepositorio(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}