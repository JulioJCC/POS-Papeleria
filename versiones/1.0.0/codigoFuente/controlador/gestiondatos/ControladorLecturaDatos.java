package codigoFuente.controlador.gestiondatos;

import codigoFuente.servicio.GestorDatos;
import codigoFuente.excepcion.repositorio.ExcepcionLecturaRepositorio;
import codigoFuente.excepcion.repositorio.ExcepcionEscrituraRepositorio;
import codigoFuente.excepcion.repositorio.ExcepcionFormatoRepositorio;

public class ControladorLecturaDatos {
    private final GestorDatos gestorDatos;
    public ControladorLecturaDatos(GestorDatos gestorDatos) {
        this.gestorDatos = gestorDatos;
    }
    public void cargarDatos()
        throws ExcepcionLecturaRepositorio, ExcepcionEscrituraRepositorio, ExcepcionFormatoRepositorio {
        gestorDatos.cargarDatos();
    }
}
