package codigoFuente.controlador.gestiondatos;

import codigoFuente.servicio.GestorDatos;
import codigoFuente.excepcion.repositorio.ExcepcionEscrituraRepositorio;
import codigoFuente.excepcion.repositorio.ExcepcionFormatoRepositorio;

public class ControladorGuardadoDatos {
    private final GestorDatos gestorDatos;
    public ControladorGuardadoDatos(GestorDatos gestorDatos) {
        this.gestorDatos = gestorDatos;
    }
    public void guardarDatos()
        throws ExcepcionEscrituraRepositorio, ExcepcionFormatoRepositorio {
        gestorDatos.guardarDatos();
    }
}
