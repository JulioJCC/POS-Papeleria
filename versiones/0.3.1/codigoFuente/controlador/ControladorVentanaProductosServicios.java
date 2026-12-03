
package codigoFuente.controlador;

import codigoFuente.servicio.GestorDatos;
import codigoFuente.vista.VentanaProductosServicios;

public class ControladorVentanaProductosServicios {
    private final VentanaProductosServicios ventanaProductosServicios;
    private final GestorDatos gestorDatos;

    public ControladorVentanaProductosServicios(GestorDatos gestorDatos) {
        this.gestorDatos = gestorDatos;
        ventanaProductosServicios = new VentanaProductosServicios();
        configurarEventos();
    }

    private void configurarEventos() {
        ventanaProductosServicios.obtenerBotonAdministrarProductosServicios()
            .addActionListener(e -> abrirAdministracionProductosServicios());

        ventanaProductosServicios.obtenerBotonDescuentos()
            .addActionListener(e -> abrirAdministracionDescuentos());

        ventanaProductosServicios.obtenerBotonCategorias()
            .addActionListener(e -> abrirAdministracionCategorias());

        ventanaProductosServicios.obtenerBotonInsumos()
            .addActionListener(e -> abrirAdministracionInsumos());

        ventanaProductosServicios.obtenerBotonMenuPrincipal()
            .addActionListener(e -> regresarMenuPrincipal());
    }

    private void abrirAdministracionProductosServicios() {
        ControladorVentanaAdministrarProductosServicios controlador =
            new ControladorVentanaAdministrarProductosServicios(gestorDatos);
        controlador.iniciar();
        ventanaProductosServicios.dispose();
    }

    private void abrirAdministracionCategorias() {
        ControladorVentanaAdministrarCategorias controlador =
            new ControladorVentanaAdministrarCategorias(gestorDatos);
        controlador.iniciar();
        ventanaProductosServicios.dispose();
    }

    private void abrirAdministracionInsumos() {
        ControladorVentanaAdministrarInsumos controlador =
            new ControladorVentanaAdministrarInsumos(gestorDatos);
        controlador.iniciar();
        ventanaProductosServicios.dispose();
    }
    private void abrirAdministracionDescuentos() {
        ControladorVentanaAdministrarDescuentos controlador =
            new ControladorVentanaAdministrarDescuentos(gestorDatos);
        controlador.iniciar();
        ventanaProductosServicios.dispose();
    }

    private void regresarMenuPrincipal() {
        ControladorVentanaPrincipal controladorPrincipal =
            new ControladorVentanaPrincipal(gestorDatos);
        controladorPrincipal.iniciar();
        ventanaProductosServicios.dispose();
    }

    public void iniciar() {
        ventanaProductosServicios.setVisible(true);
    }
}
