
package codigoFuente.controlador;

import codigoFuente.controlador.gestiondatos.ControladorLecturaDatos;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.vista.VentanaInicio;
import javax.swing.*;
import java.awt.Cursor;

public class ControladorVentanaInicio {
    private final VentanaInicio ventanaInicio;
    private final GestorDatos gestorDatos;
    private final ControladorLecturaDatos controladorLecturaDatos;

    public ControladorVentanaInicio() {
        gestorDatos = new GestorDatos();
        controladorLecturaDatos =
            new ControladorLecturaDatos(gestorDatos);

        ventanaInicio = new VentanaInicio();

        configurarEventos();
    }

    private void configurarEventos() {
        ventanaInicio.obtenerBotonEntrar().addActionListener(
            e -> entrarAlSistema()
        );
    }

    private void entrarAlSistema() {
        JButton botonEntrar = ventanaInicio.obtenerBotonEntrar();

        botonEntrar.setEnabled(false);
        ventanaInicio.setCursor(
            Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR)
        );

        try {
            System.out.println("Cargando datos del sistema...");

            controladorLecturaDatos.cargarDatos();

            System.out.println("Datos cargados correctamente.");

            ControladorVentanaPrincipal controladorPrincipal =
                new ControladorVentanaPrincipal(gestorDatos);

            controladorPrincipal.iniciar();

            ventanaInicio.dispose();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                ventanaInicio,
                "No fue posible cargar los datos del sistema.\n\n"
                    + e.getMessage()
                    + "\n\nVerifica los archivos de datos e intenta nuevamente.",
                "Error al cargar los datos",
                JOptionPane.ERROR_MESSAGE
            );

            botonEntrar.setEnabled(true);
            ventanaInicio.setCursor(Cursor.getDefaultCursor());
        }
    }

    public void iniciar() {
        ventanaInicio.setVisible(true);
    }

    public GestorDatos obtenerGestorDatos() {
        return gestorDatos;
    }
}
