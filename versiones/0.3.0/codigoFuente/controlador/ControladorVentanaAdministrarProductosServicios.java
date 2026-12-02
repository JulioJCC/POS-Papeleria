
package codigoFuente.controlador;

import codigoFuente.modelo.articulo.Producto;
import codigoFuente.modelo.articulo.Servicio;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.vista.VentanaAdministrarProductosServicios;
import javax.swing.*;
import java.util.List;

public class ControladorVentanaAdministrarProductosServicios {
    private static final int REGISTROS_POR_PAGINA = 8;

    private final GestorDatos gestorDatos;
    private final VentanaAdministrarProductosServicios ventana;

    private boolean mostrandoProductos = true;
    private int paginaActual = 0;

    public ControladorVentanaAdministrarProductosServicios(GestorDatos gestorDatos) {
        this.gestorDatos = gestorDatos;
        this.ventana = new VentanaAdministrarProductosServicios();

        configurarEventos();
        mostrarProductos();
    }

    private void configurarEventos() {
        ventana.obtenerBotonProductos().addActionListener(e -> mostrarProductos());
        ventana.obtenerBotonServicios().addActionListener(e -> mostrarServicios());
        ventana.obtenerBotonRegistrar().addActionListener(e -> registrar());
        ventana.obtenerBotonMenuPrincipal().addActionListener(e -> regresarMenuPrincipal());
        ventana.obtenerBotonAnterior().addActionListener(e -> paginaAnterior());
        ventana.obtenerBotonSiguiente().addActionListener(e -> paginaSiguiente());

        ventana.establecerAccionModificar(this::modificarRegistro);
    }

    private void mostrarProductos() {
        mostrandoProductos = true;
        paginaActual = 0;
        actualizarVista();
    }

    private void mostrarServicios() {
        mostrandoProductos = false;
        paginaActual = 0;
        actualizarVista();
    }

    private void actualizarVista() {
        ventana.actualizarSeccion(mostrandoProductos);

        if (mostrandoProductos) {
            List<Producto> productos = gestorDatos.obtenerProductos();
            int totalPaginas = calcularTotalPaginas(productos.size());
            int indiceInicial = paginaActual * REGISTROS_POR_PAGINA;
            int indiceFinal = Math.min(
                indiceInicial + REGISTROS_POR_PAGINA,
                productos.size()
            );

            List<Producto> productosPagina =
                productos.subList(indiceInicial, indiceFinal);

            ventana.mostrarProductos(productosPagina, indiceInicial);
            ventana.establecerIndiceInicialModificar(indiceInicial);

            actualizarControles(totalPaginas);
        } else {
            List<Servicio> servicios = gestorDatos.obtenerServicios();
            int totalPaginas = calcularTotalPaginas(servicios.size());
            int indiceInicial = paginaActual * REGISTROS_POR_PAGINA;
            int indiceFinal = Math.min(
                indiceInicial + REGISTROS_POR_PAGINA,
                servicios.size()
            );

            List<Servicio> serviciosPagina =
                servicios.subList(indiceInicial, indiceFinal);

            ventana.mostrarServicios(serviciosPagina, indiceInicial);
            ventana.establecerIndiceInicialModificar(indiceInicial);

            actualizarControles(totalPaginas);
        }
    }

    private int calcularTotalPaginas(int cantidadRegistros) {
        return (int) Math.ceil(
            (double) cantidadRegistros / REGISTROS_POR_PAGINA
        );
    }

    private void actualizarControles(int totalPaginas) {
        boolean mostrarAnterior = paginaActual > 0;
        boolean mostrarSiguiente = paginaActual < totalPaginas - 1;

        ventana.actualizarPaginacion(
            mostrarAnterior,
            mostrarSiguiente,
            paginaActual,
            totalPaginas
        );
    }

    private void paginaAnterior() {
        if (paginaActual > 0) {
            paginaActual--;
            actualizarVista();
        }
    }

    private void paginaSiguiente() {
        int cantidadRegistros = mostrandoProductos
            ? gestorDatos.obtenerProductos().size()
            : gestorDatos.obtenerServicios().size();

        int totalPaginas = calcularTotalPaginas(cantidadRegistros);

        if (paginaActual < totalPaginas - 1) {
            paginaActual++;
            actualizarVista();
        }
    }

    private void registrar() {
        String tipo = mostrandoProductos ? "producto" : "servicio";

        JOptionPane.showMessageDialog(
            ventana,
            "La ventana para registrar un " + tipo
                + " se implementará en el siguiente módulo.",
            "Registro pendiente",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void modificarRegistro(int indice) {
        if (mostrandoProductos) {
            List<Producto> productos = gestorDatos.obtenerProductos();

            if (indice >= 0 && indice < productos.size()) {
                Producto producto = productos.get(indice);

                JOptionPane.showMessageDialog(
                    ventana,
                    "Producto seleccionado: "
                        + producto.obtenerNombreArticulo()
                        + "\nCódigo: " + producto.obtenerIdArticulo()
                        + "\n\nLa ventana de modificación se implementará después.",
                    "Modificar producto",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        } else {
            List<Servicio> servicios = gestorDatos.obtenerServicios();

            if (indice >= 0 && indice < servicios.size()) {
                Servicio servicio = servicios.get(indice);

                JOptionPane.showMessageDialog(
                    ventana,
                    "Servicio seleccionado: "
                        + servicio.obtenerNombreArticulo()
                        + "\n\nLa ventana de modificación se implementará después.",
                    "Modificar servicio",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        }
    }

    private void regresarMenuPrincipal() {
        ControladorVentanaPrincipal controladorPrincipal =
            new ControladorVentanaPrincipal(gestorDatos);

        controladorPrincipal.iniciar();
        ventana.dispose();
    }

    public void iniciar() {
        ventana.setVisible(true);
    }
}
