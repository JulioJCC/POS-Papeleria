
package codigoFuente.controlador;

import codigoFuente.modelo.articulo.Producto;
import codigoFuente.modelo.Insumo;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.servicio.consulta.ServicioConsultaInventario;
import codigoFuente.vista.VentanaInventario;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

public class ControladorVentanaInventario {
    private static final int REGISTROS_POR_PAGINA = 8;

    private final GestorDatos gestorDatos;
    private final ServicioConsultaInventario servicioConsulta;
    private final VentanaInventario ventana;

    private List<Producto> productos;
    private List<Insumo> insumos;

    private int paginaActual;
    private boolean mostrandoProductos;

    public ControladorVentanaInventario(GestorDatos gestorDatos) {
        this.gestorDatos = gestorDatos;
        this.servicioConsulta = new ServicioConsultaInventario(gestorDatos);
        this.ventana = new VentanaInventario();

        paginaActual = 0;
        mostrandoProductos = true;

        cargarDatos();
        configurarEventos();
        actualizarVista();

        ventana.setVisible(true);
    }

    private void cargarDatos() {
        productos = servicioConsulta.obtenerProductosActivos();
        insumos = servicioConsulta.obtenerInsumos();
    }

    private void configurarEventos() {
        ventana.obtenerBotonProductos().addActionListener(
            e -> mostrarProductos()
        );

        ventana.obtenerBotonInsumos().addActionListener(
            e -> mostrarInsumos()
        );

        ventana.obtenerBotonAnterior().addActionListener(
            e -> paginaAnterior()
        );

        ventana.obtenerBotonSiguiente().addActionListener(
            e -> paginaSiguiente()
        );

        ventana.obtenerBotonMenuPrincipal().addActionListener(
            e -> regresarMenuPrincipal()
        );

        ventana.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                regresarMenuPrincipal();
            }
        });
    }

    private void mostrarProductos() {
        mostrandoProductos = true;
        paginaActual = 0;
        actualizarVista();
    }

    private void mostrarInsumos() {
        mostrandoProductos = false;
        paginaActual = 0;
        actualizarVista();
    }

    private void actualizarVista() {
        int totalRegistros = mostrandoProductos
            ? productos.size()
            : insumos.size();

        int totalPaginas = calcularTotalPaginas(totalRegistros);

        int inicio = paginaActual * REGISTROS_POR_PAGINA;
        int fin = Math.min(
            inicio + REGISTROS_POR_PAGINA,
            totalRegistros
        );

        if (mostrandoProductos) {
            List<Producto> productosPagina = productos.subList(inicio, fin);

            ventana.mostrarProductos(productosPagina, inicio);

        } else {
            List<Insumo> insumosPagina = insumos.subList(inicio, fin);

            ventana.mostrarInsumos(insumosPagina, inicio);
        }

        ventana.actualizarPaginacion(
            paginaActual > 0,
            paginaActual < totalPaginas - 1,
            paginaActual,
            totalPaginas
        );

        ventana.actualizarSeccion(mostrandoProductos);
    }

    private int calcularTotalPaginas(int totalRegistros) {
        return Math.max(
            1,
            (int) Math.ceil(
                totalRegistros / (double) REGISTROS_POR_PAGINA
            )
        );
    }

    private void paginaAnterior() {
        if (paginaActual > 0) {
            paginaActual--;
            actualizarVista();
        }
    }

    private void paginaSiguiente() {
        int totalRegistros = mostrandoProductos
            ? productos.size()
            : insumos.size();

        int totalPaginas = calcularTotalPaginas(totalRegistros);

        if (paginaActual < totalPaginas - 1) {
            paginaActual++;
            actualizarVista();
        }
    }

    private void regresarMenuPrincipal() {
        ventana.dispose();
        new ControladorVentanaPrincipal(gestorDatos).iniciar();
    }
}
