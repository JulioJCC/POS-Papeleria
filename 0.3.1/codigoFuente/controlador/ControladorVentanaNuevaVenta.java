
package codigoFuente.controlador;

import codigoFuente.modelo.Venta;
import codigoFuente.modelo.DetalleVenta;
import codigoFuente.modelo.Categoria;
import codigoFuente.modelo.articulo.Producto;
import codigoFuente.modelo.articulo.Servicio;
import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.modelo.descuento.DescuentoArticulo;
import codigoFuente.modelo.descuento.DescuentoCategoria;
import codigoFuente.modelo.descuento.DescuentoVenta;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.servicio.ServicioVenta;
import codigoFuente.vista.VentanaNuevaVenta;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ControladorVentanaNuevaVenta {
    private final GestorDatos gestorDatos;
    private final VentanaNuevaVenta ventana;
    private final ServicioVenta servicioVenta;
    private final Venta venta;
    private final Map<String, String> categoriasPorArticulo;

    public ControladorVentanaNuevaVenta(GestorDatos gestorDatos) {
        this.gestorDatos = gestorDatos;
        this.ventana = new VentanaNuevaVenta();
        this.servicioVenta = new ServicioVenta();
        this.venta = new Venta("VEN-" + System.currentTimeMillis());
        this.categoriasPorArticulo = new HashMap<>();

        cargarCategoriasPorArticulo();
        configurarEventos();
        actualizarVista();

        ventana.setVisible(true);
    }

    private void cargarCategoriasPorArticulo() {
        for (Producto producto : gestorDatos.obtenerProductos()) {
            Categoria categoria = producto.obtenerCategoriaProducto();

            if (categoria != null) {
                categoriasPorArticulo.put(
                    producto.obtenerIdArticulo(),
                    categoria.obtenerIdCategoria()
                );
            }
        }
    }

    private void configurarEventos() {
        ventana.establecerAccionEliminarDetalle(
            this::eliminarDetalle
        );

        ventana.establecerAccionEliminarDescuento(
            this::eliminarDescuento
        );

        ventana.establecerAccionAgregarProducto(
            this::abrirAgregarArticulo
        );

        ventana.obtenerBotonAgregarDescuento().addActionListener(
            e -> abrirAgregarDescuento()
        );

        ventana.obtenerBotonProcesarPago().addActionListener(
            e -> abrirProcesarPago()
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

    private void abrirAgregarArticulo() {
        new ControladorVentanaAgregarArticulo(
            gestorDatos,
            this::agregarDetalle
        );
    }

    private void abrirAgregarDescuento() {
        new ControladorVentanaAgregarDescuento(
            gestorDatos,
            venta,
            categoriasPorArticulo,
            this::agregarDescuento
        );
    }

    private void abrirProcesarPago() {
        if (venta.obtenerDetallesVenta().isEmpty()) {
            ventana.mostrarError(
                "Agrega al menos un artículo antes de procesar el pago."
            );
            return;
        }

        new ControladorVentanaProcesarPago(
            gestorDatos,
            venta,
            categoriasPorArticulo,
            this::finalizarVenta
        );
    }

    private void finalizarVenta() {
        ventana.dispose();
        new ControladorVentanaPrincipal(gestorDatos).iniciar();
    }

    private void actualizarVista() {
        actualizarTablaDetalles();
        actualizarTablaDescuentos();
        actualizarImportes();
    }

    private void actualizarTablaDetalles() {
        List<DetalleVenta> detalles = venta.obtenerDetallesVenta();
        Object[][] datos = new Object[detalles.size()][5];

        for (int i = 0; i < detalles.size(); i++) {
            DetalleVenta detalle = detalles.get(i);

            datos[i][0] = obtenerCodigoArticulo(
                detalle.obtenerIdArticulo()
            );
            datos[i][1] = detalle.obtenerNombreArticulo();
            datos[i][2] = detalle.obtenerCantidad();
            datos[i][3] = String.format(
                "$%.2f",
                detalle.obtenerPrecioUnitario()
            );
            datos[i][4] = "Eliminar";
        }

        ventana.mostrarDetalles(datos);
    }

    private String obtenerCodigoArticulo(String idArticulo) {
        for (Producto producto : gestorDatos.obtenerProductos()) {
            if (producto.obtenerIdArticulo().equals(idArticulo)) {
                return producto.obtenerCodigoProducto();
            }
        }

        for (Servicio servicio : gestorDatos.obtenerServicios()) {
            if (servicio.obtenerIdArticulo().equals(idArticulo)) {
                return servicio.obtenerIdArticulo();
            }
        }

        return idArticulo;
    }

    private void actualizarTablaDescuentos() {
        List<Descuento> descuentos = venta.obtenerDescuentos();
        Object[][] datos = new Object[descuentos.size()][5];

        for (int i = 0; i < descuentos.size(); i++) {
            Descuento descuento = descuentos.get(i);

            datos[i][0] = descuento.obtenerIdDescuento();
            datos[i][1] = descuento.obtenerNombreDescuento();
            datos[i][2] = descuento.obtenerPorcentajeDescuento() + "%";
            datos[i][3] = obtenerTipoDescuento(descuento);
            datos[i][4] = "Eliminar";
        }

        ventana.mostrarDescuentos(datos);
    }

    private String obtenerTipoDescuento(Descuento descuento) {
        if (descuento instanceof DescuentoArticulo) {
            return "Artículo";
        }

        if (descuento instanceof DescuentoCategoria) {
            return "Categoría";
        }

        if (descuento instanceof DescuentoVenta) {
            return "Venta";
        }

        return "Desconocido";
    }

    private void actualizarImportes() {
        double subtotal = venta.calcularSubtotalVenta();

        double total = servicioVenta.calcularTotalVenta(
            venta,
            categoriasPorArticulo
        );

        double descuento = servicioVenta.calcularTotalDescuentos(
            venta,
            categoriasPorArticulo
        );

        ventana.actualizarImportes(subtotal, descuento, total);
    }

    private void eliminarDetalle(int indice) {
        List<DetalleVenta> detalles = venta.obtenerDetallesVenta();

        if (indice >= 0 && indice < detalles.size()) {
            String idDetalle = detalles.get(indice).obtenerIdDetalleVenta();
            venta.eliminarDetalle(idDetalle);
            actualizarVista();
        }
    }

    private void eliminarDescuento(int indice) {
        List<Descuento> descuentos = venta.obtenerDescuentos();

        if (indice >= 0 && indice < descuentos.size()) {
            String idDescuento = descuentos.get(indice).obtenerIdDescuento();
            venta.eliminarDescuento(idDescuento);
            actualizarVista();
        }
    }

    private void regresarMenuPrincipal() {
        ventana.dispose();
        new ControladorVentanaPrincipal(gestorDatos).iniciar();
    }

    public void agregarDetalle(DetalleVenta detalle) {
        if (detalle != null) {
            venta.agregarDetalle(detalle);
            actualizarVista();
        }
    }

    public void agregarDescuento(Descuento descuento) {
        if (descuento != null) {
            venta.agregarDescuento(descuento);
            actualizarVista();
        }
    }

    public Venta obtenerVenta() {
        return venta;
    }
}
