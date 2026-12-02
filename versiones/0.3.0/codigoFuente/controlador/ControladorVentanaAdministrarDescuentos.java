
package codigoFuente.controlador;

import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.vista.VentanaAdministrarDescuentos;
import javax.swing.*;
import java.util.List;

public class ControladorVentanaAdministrarDescuentos {
    private static final int REGISTROS_POR_PAGINA = 8;

    private final GestorDatos gestorDatos;
    private final VentanaAdministrarDescuentos ventanaDescuentos;
    private final List<Descuento> descuentos;

    private int paginaActual;

    public ControladorVentanaAdministrarDescuentos(GestorDatos gestorDatos) {
        this.gestorDatos = gestorDatos;
        this.ventanaDescuentos = new VentanaAdministrarDescuentos();
        this.descuentos = gestorDatos.obtenerDescuentos();
        this.paginaActual = 0;

        configurarEventos();
        actualizarTabla();
    }

    private void configurarEventos() {
        ventanaDescuentos.obtenerBotonRegistrar()
            .addActionListener(e -> mostrarAvisoPendiente("registrar"));

        ventanaDescuentos.establecerAccionModificar(
            indice -> mostrarAvisoPendiente("modificar")
        );

        ventanaDescuentos.obtenerBotonAnterior()
            .addActionListener(e -> paginaAnterior());

        ventanaDescuentos.obtenerBotonSiguiente()
            .addActionListener(e -> paginaSiguiente());

        ventanaDescuentos.obtenerBotonMenuPrincipal()
            .addActionListener(e -> regresarMenuPrincipal());
    }

    private void actualizarTabla() {
        int totalPaginas = (int) Math.ceil(
            (double) descuentos.size() / REGISTROS_POR_PAGINA
        );

        int indiceInicial = paginaActual * REGISTROS_POR_PAGINA;
        int indiceFinal = Math.min(
            indiceInicial + REGISTROS_POR_PAGINA,
            descuentos.size()
        );

        List<Descuento> descuentosPagina =
            descuentos.subList(indiceInicial, indiceFinal);

        ventanaDescuentos.mostrarDescuentos(descuentosPagina);

        ventanaDescuentos.actualizarPaginacion(
            paginaActual > 0,
            paginaActual < totalPaginas - 1,
            paginaActual,
            totalPaginas
        );
    }

    private void paginaAnterior() {
        if (paginaActual > 0) {
            paginaActual--;
            actualizarTabla();
        }
    }

    private void paginaSiguiente() {
        int totalPaginas = (int) Math.ceil(
            (double) descuentos.size() / REGISTROS_POR_PAGINA
        );

        if (paginaActual < totalPaginas - 1) {
            paginaActual++;
            actualizarTabla();
        }
    }

    private void mostrarAvisoPendiente(String accion) {
        JOptionPane.showMessageDialog(
            ventanaDescuentos,
            "La funcionalidad para " + accion +
                " descuentos se implementará próximamente.",
            "Funcionalidad en desarrollo",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void regresarMenuPrincipal() {
        ControladorVentanaPrincipal controladorPrincipal =
            new ControladorVentanaPrincipal(gestorDatos);

        controladorPrincipal.iniciar();
        ventanaDescuentos.dispose();
    }

    public void iniciar() {
        ventanaDescuentos.setVisible(true);
    }
}
