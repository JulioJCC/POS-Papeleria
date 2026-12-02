
package codigoFuente.controlador;
import codigoFuente.modelo.Insumo;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.vista.VentanaAdministrarInsumos;
import javax.swing.*;
import java.util.List;
public class ControladorVentanaAdministrarInsumos {
    private static final int REGISTROS_POR_PAGINA = 8;
    private final GestorDatos gestorDatos;
    private final VentanaAdministrarInsumos ventana;
    private int paginaActual = 0;
    public ControladorVentanaAdministrarInsumos(GestorDatos gestorDatos) {
        this.gestorDatos = gestorDatos;
        ventana = new VentanaAdministrarInsumos();
        configurarEventos();
        actualizarVista();
    }
    private void configurarEventos() {
        ventana.obtenerBotonRegistrar().addActionListener(e -> mostrarModuloPendiente("registrar insumos"));
        ventana.obtenerBotonAnterior().addActionListener(e -> cambiarPagina(-1));
        ventana.obtenerBotonSiguiente().addActionListener(e -> cambiarPagina(1));
        ventana.obtenerBotonMenuPrincipal().addActionListener(e -> regresarMenuPrincipal());
        ventana.establecerAccionModificar(fila -> mostrarModuloPendiente("modificar insumos"));
    }
    private void actualizarVista() {
        List<Insumo> insumos = gestorDatos.obtenerInsumos();
        int totalPaginas = (int) Math.ceil((double) insumos.size() / REGISTROS_POR_PAGINA);
        if (totalPaginas > 0 && paginaActual >= totalPaginas) paginaActual = totalPaginas - 1;
        int inicio = paginaActual * REGISTROS_POR_PAGINA;
        int fin = Math.min(inicio + REGISTROS_POR_PAGINA, insumos.size());
        ventana.mostrarInsumos(insumos.subList(inicio, fin));
        ventana.actualizarPaginacion(paginaActual > 0, paginaActual < totalPaginas - 1, paginaActual, totalPaginas);
    }
    private void cambiarPagina(int cambio) {
        paginaActual += cambio;
        actualizarVista();
    }
    private void mostrarModuloPendiente(String accion) {
        JOptionPane.showMessageDialog(
            ventana,
            "La funcionalidad para " + accion + " se implementará próximamente.",
            "Funcionalidad pendiente",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
    private void regresarMenuPrincipal() {
        new ControladorVentanaPrincipal(gestorDatos).iniciar();
        ventana.dispose();
    }
    public void iniciar() {
        ventana.setVisible(true);
    }
}
