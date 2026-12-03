
package codigoFuente.controlador;

import javax.swing.*;

import codigoFuente.controlador.gestiondatos.ControladorGuardadoDatos;
import codigoFuente.controlador.ControladorVentanaReporteVentas;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.vista.VentanaPrincipal;

public class ControladorVentanaPrincipal {
    private final VentanaPrincipal ventanaPrincipal;
    private final GestorDatos gestorDatos;
    private final ControladorGuardadoDatos controladorGuardadoDatos;

    public ControladorVentanaPrincipal(GestorDatos gestorDatos) {
        this.gestorDatos = gestorDatos;
        this.controladorGuardadoDatos =
            new ControladorGuardadoDatos(gestorDatos);
        ventanaPrincipal = new VentanaPrincipal();
        configurarEventos();
    }

    private void configurarEventos() {
        ventanaPrincipal.obtenerBotonNuevaVenta().addActionListener(
            e -> abrirNuevaVenta()
        );

        ventanaPrincipal.obtenerBotonInventario().addActionListener(
            e -> abrirInventario()
        );

        ventanaPrincipal.obtenerBotonProductosServicios().addActionListener(
            e -> abrirProductosServicios()
        );

        ventanaPrincipal.obtenerBotonReportes().addActionListener(
            e -> abrirReportes()
        );

        ventanaPrincipal.obtenerBotonSalir().addActionListener(
            e -> confirmarSalida()
        );
    }

    private void abrirNuevaVenta() {
        new ControladorVentanaNuevaVenta(gestorDatos);
        ventanaPrincipal.dispose();
    }

    private void abrirInventario() {
        new ControladorVentanaInventario(gestorDatos);
        ventanaPrincipal.dispose();
    }

    private void abrirProductosServicios() {
        ControladorVentanaProductosServicios controlador =
            new ControladorVentanaProductosServicios(gestorDatos);

        controlador.iniciar();
        ventanaPrincipal.dispose();
    }

    private void abrirReportes() {
        new ControladorVentanaReporteVentas(gestorDatos);
        ventanaPrincipal.dispose();
    }
/*
    private void mostrarModuloPendiente(String nombreModulo) {
        JOptionPane.showMessageDialog(
            ventanaPrincipal,
            "El módulo de " + nombreModulo + " se implementará próximamente.",
            "Módulo en desarrollo",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
*/
    private void confirmarSalida() {
        int respuesta = JOptionPane.showConfirmDialog(
            ventanaPrincipal,
            "¿Deseas salir del sistema?\n\n"
                + "Se guardarán los datos antes de cerrar la aplicación.",
            "Confirmar salida",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        if (respuesta == JOptionPane.YES_OPTION) {
            guardarYSalir();
        }
    }

    private void guardarYSalir() {
        JButton botonSalir = ventanaPrincipal.obtenerBotonSalir();
        botonSalir.setEnabled(false);
        ventanaPrincipal.setCursor(
            java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.WAIT_CURSOR)
        );

        try {
            controladorGuardadoDatos.guardarDatos();

            JOptionPane.showMessageDialog(
                ventanaPrincipal,
                "Los datos se guardaron correctamente.\n"
                    + "El sistema se cerrará.",
                "Datos guardados",
                JOptionPane.INFORMATION_MESSAGE
            );

            ventanaPrincipal.dispose();
            System.exit(0);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                ventanaPrincipal,
                "No fue posible guardar los datos.\n\n"
                    + e.getMessage()
                    + "\n\nEl sistema permanecerá abierto.",
                "Error al guardar",
                JOptionPane.ERROR_MESSAGE
            );

            botonSalir.setEnabled(true);
            ventanaPrincipal.setCursor(java.awt.Cursor.getDefaultCursor());
        }
    }

    public void iniciar() {
        ventanaPrincipal.setVisible(true);
    }

    public GestorDatos obtenerGestorDatos() {
        return gestorDatos;
    }
}
