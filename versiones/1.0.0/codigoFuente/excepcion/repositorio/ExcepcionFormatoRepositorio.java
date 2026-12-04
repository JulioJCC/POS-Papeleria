package codigoFuente.excepcion.repositorio;

public class ExcepcionFormatoRepositorio extends Exception {
    public ExcepcionFormatoRepositorio(String mensaje) {
        super(mensaje);
    }

    public ExcepcionFormatoRepositorio(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}