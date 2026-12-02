
package codigoFuente.controlador;
import codigoFuente.modelo.Categoria;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.vista.VentanaAdministrarCategorias;
import javax.swing.*;
import java.util.List;
public class ControladorVentanaAdministrarCategorias {
    private static final int REGISTROS_POR_PAGINA = 8;
    private final GestorDatos gestorDatos;
    private final VentanaAdministrarCategorias ventana;
    private int paginaActual = 0;
    public ControladorVentanaAdministrarCategorias(GestorDatos gestorDatos) {
        this.gestorDatos = gestorDatos;
        ventana = new VentanaAdministrarCategorias();
        configurarEventos();
        actualizarVista();
    }
    private void configurarEventos() {
        ventana.obtenerBotonRegistrar().addActionListener(e -> mostrarModuloPendiente("registrar categorías"));
        ventana.obtenerBotonAnterior().addActionListener(e -> cambiarPagina(-1));
        ventana.obtenerBotonSiguiente().addActionListener(e -> cambiarPagina(1));
        ventana.obtenerBotonMenuPrincipal().addActionListener(e -> regresarMenuPrincipal());
        ventana.establecerAccionModificar(fila -> mostrarModuloPendiente("modificar categorías"));
    }
    private void actualizarVista() {
        List<Categoria> categorias = gestorDatos.obtenerCategorias();
        int totalPaginas = (int) Math.ceil((double) categorias.size() / REGISTROS_POR_PAGINA);
        if (totalPaginas > 0 && paginaActual >= totalPaginas) paginaActual = totalPaginas - 1;
        int inicio = paginaActual * REGISTROS_POR_PAGINA;
        int fin = Math.min(inicio + REGISTROS_POR_PAGINA, categorias.size());
        ventana.mostrarCategorias(categorias.subList(inicio, fin));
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
