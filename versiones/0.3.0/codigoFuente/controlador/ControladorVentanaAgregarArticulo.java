
package codigoFuente.controlador;

import codigoFuente.excepcion.CantidadExcedeExistenciasException;
import codigoFuente.modelo.DetalleVenta;
import codigoFuente.modelo.articulo.Articulo;
import codigoFuente.modelo.articulo.Producto;
import codigoFuente.modelo.articulo.Servicio;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.servicio.consulta.ServicioConsultaInventario;
import codigoFuente.vista.VentanaAgregarArticulo;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.function.Consumer;

public class ControladorVentanaAgregarArticulo {
    private final GestorDatos gestorDatos;
    private final ServicioConsultaInventario servicioConsultaInventario;
    private final VentanaAgregarArticulo ventana;
    private final Consumer<DetalleVenta> accionAgregarDetalle;
    private final List<Producto> productosDisponibles;
    private final List<Servicio> serviciosActivos;
    private Articulo articuloSeleccionado;
    private boolean esProducto;
    private double cantidadConfirmada;
    public ControladorVentanaAgregarArticulo(
        GestorDatos gestorDatos,
        Consumer<DetalleVenta> accionAgregarDetalle
    ) {
        this.gestorDatos = gestorDatos;
        this.accionAgregarDetalle = accionAgregarDetalle;
        this.servicioConsultaInventario = new ServicioConsultaInventario(gestorDatos);
        this.ventana = new VentanaAgregarArticulo();
        this.productosDisponibles = new ArrayList<>();
        this.serviciosActivos = new ArrayList<>();
        cargarArticulosDisponibles();
        configurarEventos();
        ventana.setVisible(true);
    }
    private void cargarArticulosDisponibles() {
        for (Producto producto : servicioConsultaInventario.obtenerProductosActivos()) {
            if (producto.obtenerCantidadProducto() > 0) {
                productosDisponibles.add(producto);
            }
        }
        for (Servicio servicio : gestorDatos.obtenerServicios()) {
            if (servicio.obtenerEstaActivoArticulo()) {
                serviciosActivos.add(servicio);
            }
        }
    }
    private void configurarEventos() {
        ventana.establecerAccionSeleccionArticulo(this::seleccionarArticulo);
        ventana.obtenerCampoBusqueda().getDocument().addDocumentListener(
            new DocumentListener() {
                @Override
                public void insertUpdate(DocumentEvent e) {
                    buscarArticulos();
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    buscarArticulos();
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    buscarArticulos();
                }
            }
        );
        ventana.obtenerBotonConfirmarCantidad().addActionListener(
            e -> confirmarCantidad()
        );
        ventana.obtenerBotonAgregar().addActionListener(
            e -> agregarArticulo()
        );
        ventana.obtenerBotonCancelar().addActionListener(
            e -> ventana.dispose()
        );
    }
    private void buscarArticulos() {
        String texto = ventana.obtenerCampoBusqueda()
            .getText()
            .trim()
            .toLowerCase(Locale.ROOT);
        articuloSeleccionado = null;
        cantidadConfirmada = 0;
        ventana.limpiarDatosArticulo();
        if (texto.isEmpty()) {
            ventana.mostrarSugerencias(new ArrayList<>());
            return;
        }
        List<String> sugerencias = new ArrayList<>();
        for (Producto producto : productosDisponibles) {
            String nombre = producto.obtenerNombreArticulo();
            String id = producto.obtenerIdArticulo();
            String codigo = producto.obtenerCodigoProducto();
            if (nombre.toLowerCase(Locale.ROOT).contains(texto) ||
                id.toLowerCase(Locale.ROOT).contains(texto) ||
                codigo.toLowerCase(Locale.ROOT).contains(texto)) {
                sugerencias.add(nombre + " (ID: " + id + ")");
            }
        }
        for (Servicio servicio : serviciosActivos) {
            String nombre = servicio.obtenerNombreArticulo();
            String id = servicio.obtenerIdArticulo();
            if (nombre.toLowerCase(Locale.ROOT).contains(texto) ||
                id.toLowerCase(Locale.ROOT).contains(texto)) {
                sugerencias.add(nombre + " (ID: " + id + ")");
            }
        }
        ventana.mostrarSugerencias(sugerencias);
    }
    private void seleccionarArticulo(String identificador) {
        articuloSeleccionado = null;
        cantidadConfirmada = 0;
        ventana.limpiarDatosArticulo();
        String id = obtenerIdDeSugerencia(identificador);
        if (id == null) {
            ventana.mostrarError("No se pudo identificar el artículo seleccionado.");
            return;
        }
        for (Producto producto : productosDisponibles) {
            if (producto.obtenerIdArticulo().equals(id)) {
                articuloSeleccionado = producto;
                esProducto = true;
                break;
            }
        }
        if (articuloSeleccionado == null) {
            for (Servicio servicio : serviciosActivos) {
                if (servicio.obtenerIdArticulo().equals(id)) {
                    articuloSeleccionado = servicio;
                    esProducto = false;
                    break;
                }
            }
        }
        if (articuloSeleccionado == null) {
            ventana.mostrarError("No se encontró un artículo activo y disponible.");
            return;
        }
        String disponibilidad = esProducto
            ? String.valueOf(((Producto) articuloSeleccionado).obtenerCantidadProducto())
            : "Servicio activo";
        ventana.mostrarDatosArticulo(
            articuloSeleccionado,
            id,
            esProducto ? "Producto" : "Servicio",
            disponibilidad
        );
    }
    private String obtenerIdDeSugerencia(String sugerencia) {
        int inicio = sugerencia.lastIndexOf("(ID: ");
        if (inicio < 0 || !sugerencia.endsWith(")")) {
            return null;
        }
        return sugerencia.substring(inicio + 5, sugerencia.length() - 1).trim();
    }
    private void confirmarCantidad() {
        if (articuloSeleccionado == null) {
            ventana.mostrarError("Primero debes seleccionar un artículo.");
            return;
        }
        String textoCantidad = ventana.obtenerCampoCantidad().getText().trim();
        if (textoCantidad.isEmpty()) {
            ventana.mostrarError("Debes indicar una cantidad.");
            return;
        }
        try {
            double cantidad = Double.parseDouble(textoCantidad);
            if (!Double.isFinite(cantidad) || cantidad <= 0) {
                ventana.mostrarError("La cantidad debe ser un número positivo.");
                return;
            }
            if (esProducto && cantidad != Math.floor(cantidad)) {
                ventana.mostrarError("La cantidad de un producto debe ser un número entero.");
                return;
            }
            if (esProducto) {
                Producto producto = (Producto) articuloSeleccionado;
                int existencias = producto.obtenerCantidadProducto();
                if (cantidad > existencias) {
                    throw new CantidadExcedeExistenciasException(
                        "La cantidad solicitada supera las existencias disponibles. " +
                        "Existencias: " + existencias
                    );
                }
            }
            cantidadConfirmada = cantidad;
            double subtotal = cantidad * articuloSeleccionado.obtenerPrecioArticulo();
            ventana.actualizarSubtotal(subtotal);
            ventana.establecerCantidadConfirmada(true);
        } catch (NumberFormatException e) {
            ventana.mostrarError("Ingresa una cantidad numérica válida.");
        } catch (CantidadExcedeExistenciasException e) {
            cantidadConfirmada = 0;
            ventana.establecerCantidadConfirmada(false);
            ventana.mostrarError(e.getMessage());
        }
    }
    private void agregarArticulo() {
        if (articuloSeleccionado == null || cantidadConfirmada <= 0) {
            ventana.mostrarError("Primero debes confirmar una cantidad válida.");
            return;
        }
        if (!articuloSeleccionado.obtenerEstaActivoArticulo()) {
            ventana.mostrarError("El artículo ya no se encuentra activo.");
            return;
        }
        if (esProducto) {
            Producto producto = (Producto) articuloSeleccionado;
            if (cantidadConfirmada > producto.obtenerCantidadProducto()) {
                ventana.mostrarError(
                    "Las existencias cambiaron. Disponibles: " +
                    producto.obtenerCantidadProducto()
                );
                ventana.establecerCantidadConfirmada(false);
                return;
            }
        }
        DetalleVenta detalle = new DetalleVenta(
            UUID.randomUUID().toString(),
            articuloSeleccionado.obtenerIdArticulo(),
            articuloSeleccionado.obtenerNombreArticulo(),
            cantidadConfirmada,
            articuloSeleccionado.obtenerPrecioArticulo()
        );
        accionAgregarDetalle.accept(detalle);
        ventana.dispose();
    }
}
