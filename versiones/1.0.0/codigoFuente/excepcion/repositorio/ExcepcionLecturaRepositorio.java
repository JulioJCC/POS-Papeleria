package codigoFuente.excepcion.repositorio;

public class ExcepcionLecturaRepositorio extends Exception {
    public ExcepcionLecturaRepositorio(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}