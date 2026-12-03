import javax.swing.SwingUtilities;

import codigoFuente.controlador.ControladorVentanaInicio;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {ControladorVentanaInicio controlador = new ControladorVentanaInicio();controlador.iniciar();});
    }
}
