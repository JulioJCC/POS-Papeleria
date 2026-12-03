
package codigoFuente.controlador;

import codigoFuente.modelo.Venta;
import codigoFuente.modelo.DetalleVenta;
import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.modelo.descuento.DescuentoArticulo;
import codigoFuente.modelo.descuento.DescuentoCategoria;
import codigoFuente.modelo.descuento.DescuentoVenta;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.servicio.consulta.DescuentoConsultaEstado;
import codigoFuente.vista.VentanaAgregarDescuento;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;

public class ControladorVentanaAgregarDescuento {
    private final GestorDatos gestorDatos;
    private final Venta venta;
    private final Map<String, String> categoriasPorArticulo;
    private final Consumer<Descuento> accionAgregarDescuento;
    private final DescuentoConsultaEstado consultaEstado;
    private final VentanaAgregarDescuento ventana;
    private final Map<String, Descuento> descuentosSugeridos;
    private Descuento descuentoSeleccionado;

    public ControladorVentanaAgregarDescuento(
        GestorDatos gestorDatos,
        Venta venta,
        Map<String, String> categoriasPorArticulo,
        Consumer<Descuento> accionAgregarDescuento
    ) {
        this.gestorDatos = gestorDatos;
        this.venta = venta;
        this.categoriasPorArticulo = categoriasPorArticulo;
        this.accionAgregarDescuento = accionAgregarDescuento;
        this.consultaEstado = new DescuentoConsultaEstado(gestorDatos);
        this.ventana = new VentanaAgregarDescuento();
        this.descuentosSugeridos = new HashMap<>();

        configurarEventos();
        ventana.setVisible(true);
    }

    private void configurarEventos() {
        ventana.establecerAccionSeleccionDescuento(
            this::seleccionarDescuento
        );

        ventana.obtenerCampoBusqueda().getDocument().addDocumentListener(
            new DocumentListener() {
                @Override
                public void insertUpdate(DocumentEvent e) {
                    buscarDescuentos();
                }

                @Override
                public void removeUpdate(DocumentEvent e) {
                    buscarDescuentos();
                }

                @Override
                public void changedUpdate(DocumentEvent e) {
                    buscarDescuentos();
                }
            }
        );

        ventana.obtenerBotonAgregar().addActionListener(
            e -> agregarDescuento()
        );

        ventana.obtenerBotonCancelar().addActionListener(
            e -> ventana.dispose()
        );
    }

    private void buscarDescuentos() {
        String texto = ventana.obtenerCampoBusqueda()
            .getText()
            .trim()
            .toLowerCase(Locale.ROOT);

        descuentoSeleccionado = null;
        ventana.limpiarDatosDescuento();
        descuentosSugeridos.clear();

        if (texto.isEmpty()) {
            ventana.mostrarSugerencias(new ArrayList<>());
            return;
        }

        List<String> sugerencias = new ArrayList<>();

        for (Descuento descuento : consultaEstado.obtenerDescuentosActivos()) {
            if (!esAplicable(descuento) || yaEstaAgregado(descuento)) {
                continue;
            }

            String nombre = descuento.obtenerNombreDescuento();
            String id = descuento.obtenerIdDescuento();

            if (nombre.toLowerCase(Locale.ROOT).contains(texto) ||
                id.toLowerCase(Locale.ROOT).contains(texto)) {

                String identificador = nombre + " (ID: " + id + ")";
                sugerencias.add(identificador);
                descuentosSugeridos.put(identificador, descuento);
            }
        }

        ventana.mostrarSugerencias(sugerencias);
    }


    private void seleccionarDescuento(String identificador) {
        descuentoSeleccionado = descuentosSugeridos.get(identificador);

        if (descuentoSeleccionado == null) {
            ventana.limpiarDatosDescuento();
            return;
        }

        if (!consultaEstado.estaActivo(
            descuentoSeleccionado.obtenerIdDescuento()
        ) || !esAplicable(descuentoSeleccionado) ||
            yaEstaAgregado(descuentoSeleccionado)) {

            descuentoSeleccionado = null;
            ventana.limpiarDatosDescuento();
            ventana.mostrarError(
                "El descuento ya no está disponible para esta venta."
            );
            return;
        }

        ventana.mostrarDatosDescuento(
            descuentoSeleccionado.obtenerNombreDescuento(),
            descuentoSeleccionado.obtenerIdDescuento(),
            descuentoSeleccionado.obtenerDescripcionDescuento(),
            descuentoSeleccionado.obtenerPorcentajeDescuento(),
            obtenerTipoDescuento(descuentoSeleccionado),
            obtenerAplicacionDescuento(descuentoSeleccionado)
        );
    }


    private boolean esAplicable(Descuento descuento) {
        List<DetalleVenta> detalles = venta.obtenerDetallesVenta();

        if (detalles.isEmpty()) {
            return false;
        }

        if (descuento instanceof DescuentoVenta) {
            return true;
        }

        if (descuento instanceof DescuentoArticulo) {
            String idArticulo =
                ((DescuentoArticulo) descuento).obtenerIdArticulo();

            for (DetalleVenta detalle : detalles) {
                if (detalle.obtenerIdArticulo().equals(idArticulo)) {
                    return true;
                }
            }
        }

        if (descuento instanceof DescuentoCategoria) {
            String idCategoria =
                ((DescuentoCategoria) descuento).obtenerIdCategoria();

            for (DetalleVenta detalle : detalles) {
                String categoria = categoriasPorArticulo.get(
                    detalle.obtenerIdArticulo()
                );

                if (idCategoria.equals(categoria)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean yaEstaAgregado(Descuento descuento) {
        for (Descuento descuentoAgregado : venta.obtenerDescuentos()) {
            if (descuentoAgregado.obtenerIdDescuento().equals(
                descuento.obtenerIdDescuento()
            )) {
                return true;
            }
        }
        return false;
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

    private String obtenerAplicacionDescuento(Descuento descuento) {
        if (descuento instanceof DescuentoArticulo) {
            String idArticulo =
                ((DescuentoArticulo) descuento).obtenerIdArticulo();

            for (DetalleVenta detalle : venta.obtenerDetallesVenta()) {
                if (detalle.obtenerIdArticulo().equals(idArticulo)) {
                    return detalle.obtenerNombreArticulo();
                }
            }
        }

        if (descuento instanceof DescuentoCategoria) {
            String idCategoria =
                ((DescuentoCategoria) descuento).obtenerIdCategoria();

            return "Categoría: " + idCategoria;
        }

        if (descuento instanceof DescuentoVenta) {
            return "Toda la venta";
        }

        return "No especificada";
    }

    private void agregarDescuento() {
        if (descuentoSeleccionado == null) {
            ventana.mostrarError("Selecciona un descuento primero.");
            return;
        }

        if (!consultaEstado.estaActivo(
            descuentoSeleccionado.obtenerIdDescuento()
        )) {
            ventana.mostrarError("El descuento ya no está activo.");
            ventana.limpiarDatosDescuento();
            descuentoSeleccionado = null;
            return;
        }

        if (!esAplicable(descuentoSeleccionado)) {
            ventana.mostrarError(
                "El descuento no corresponde a los artículos de la venta."
            );
            ventana.limpiarDatosDescuento();
            descuentoSeleccionado = null;
            return;
        }

        if (yaEstaAgregado(descuentoSeleccionado)) {
            ventana.mostrarError("Este descuento ya fue agregado.");
            ventana.limpiarDatosDescuento();
            descuentoSeleccionado = null;
            return;
        }

        if (accionAgregarDescuento != null) {
            accionAgregarDescuento.accept(descuentoSeleccionado);
        }

        ventana.dispose();
    }
}
