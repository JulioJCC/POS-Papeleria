
package codigoFuente.controlador;

import codigoFuente.excepcion.repositorio.ExcepcionEscrituraRepositorio;
import codigoFuente.excepcion.repositorio.ExcepcionFormatoRepositorio;
import codigoFuente.modelo.Categoria;
import codigoFuente.modelo.articulo.Producto;
import codigoFuente.modelo.articulo.Servicio;
import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.modelo.descuento.DescuentoArticulo;
import codigoFuente.modelo.descuento.DescuentoCategoria;
import codigoFuente.modelo.descuento.DescuentoVenta;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.vista.VentanaAdministrarDescuentos;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Locale;

public class ControladorVentanaAdministrarDescuentos {
    private static final int REGISTROS_POR_PAGINA = 8;
    private static final String TIPO_ARTICULO = "Artículo";
    private static final String TIPO_CATEGORIA = "Categoría";
    private static final String TIPO_VENTA = "Venta";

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
            .addActionListener(e -> registrarDescuento());

        ventanaDescuentos.establecerAccionModificar(
            fila -> modificarDescuento(
                paginaActual * REGISTROS_POR_PAGINA + fila
            )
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

    private void registrarDescuento() {
        JTextField campoNombre = new JTextField(22);
        JTextArea campoDescripcion = new JTextArea(3, 22);
        JTextField campoPorcentaje = new JTextField("0", 22);
        JComboBox<String> selectorTipo = new JComboBox<>(
            new String[]{TIPO_ARTICULO, TIPO_CATEGORIA, TIPO_VENTA}
        );
        JLabel etiquetaDestino = new JLabel("Aplicar a:");
        JComboBox<OpcionDestino> selectorDestino = new JComboBox<>();
        campoDescripcion.setLineWrap(true);
        campoDescripcion.setWrapStyleWord(true);

        selectorTipo.addActionListener(
            e -> actualizarDestinos(selectorTipo, etiquetaDestino, selectorDestino)
        );
        actualizarDestinos(selectorTipo, etiquetaDestino, selectorDestino);

        JPanel formulario = new JPanel(new GridBagLayout());
        GridBagConstraints restricciones = crearRestriccionesFormulario();
        agregarCampo(formulario, restricciones, 0, "Nombre:", campoNombre);
        agregarCampo(
            formulario,
            restricciones,
            1,
            "Descripción:",
            new JScrollPane(campoDescripcion)
        );
        agregarCampo(formulario, restricciones, 2, "Porcentaje:", campoPorcentaje);
        agregarCampo(formulario, restricciones, 3, "Tipo:", selectorTipo);
        restricciones.gridx = 0;
        restricciones.gridy = 4;
        formulario.add(etiquetaDestino, restricciones);
        restricciones.gridx = 1;
        formulario.add(selectorDestino, restricciones);

        while (true) {
            int respuesta = JOptionPane.showConfirmDialog(
                ventanaDescuentos,
                formulario,
                "Registrar descuento",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
            );
            if (respuesta != JOptionPane.OK_OPTION) {
                return;
            }

            String nombre = campoNombre.getText().trim();
            if (nombre.isEmpty()) {
                mostrarError("El nombre del descuento es obligatorio.");
                continue;
            }
            if (existeNombreDescuento(nombre, null)) {
                mostrarError("Ya existe un descuento con ese nombre.");
                continue;
            }

            double porcentaje;
            try {
                porcentaje = Double.parseDouble(campoPorcentaje.getText().trim());
                if (!Double.isFinite(porcentaje) ||
                    porcentaje < 0 || porcentaje > 100) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                mostrarError(
                    "El porcentaje debe ser un número entre 0 y 100."
                );
                continue;
            }

            String tipo = (String) selectorTipo.getSelectedItem();
            OpcionDestino destino =
                (OpcionDestino) selectorDestino.getSelectedItem();
            if (!TIPO_VENTA.equals(tipo) &&
                (destino == null || destino.id.isEmpty())) {
                mostrarError(
                    "Selecciona un artículo o una categoría para el descuento."
                );
                continue;
            }

            String id = generarIdDescuento();
            String descripcion = campoDescripcion.getText().trim();
            Descuento descuento;
            if (TIPO_ARTICULO.equals(tipo)) {
                descuento = new DescuentoArticulo(
                    id, nombre, descripcion, porcentaje, true, destino.id
                );
            } else if (TIPO_CATEGORIA.equals(tipo)) {
                descuento = new DescuentoCategoria(
                    id, nombre, descripcion, porcentaje, true, destino.id
                );
            } else {
                descuento = new DescuentoVenta(
                    id, nombre, descripcion, porcentaje, true
                );
            }

            descuentos.add(descuento);
            try {
                gestorDatos.guardarDescuentos();
            } catch (ExcepcionEscrituraRepositorio | ExcepcionFormatoRepositorio e) {
                descuentos.remove(descuento);
                JOptionPane.showMessageDialog(
                    ventanaDescuentos,
                    "No fue posible guardar el descuento.\n" + e.getMessage(),
                    "Error al guardar",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            paginaActual = (descuentos.size() - 1) / REGISTROS_POR_PAGINA;
            actualizarTabla();
            JOptionPane.showMessageDialog(
                ventanaDescuentos,
                "El descuento se registró correctamente.",
                "Descuento registrado",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
    }

    private void actualizarDestinos(
        JComboBox<String> selectorTipo,
        JLabel etiquetaDestino,
        JComboBox<OpcionDestino> selectorDestino
    ) {
        String tipo = (String) selectorTipo.getSelectedItem();
        selectorDestino.removeAllItems();
        selectorDestino.setEnabled(true);

        if (TIPO_ARTICULO.equals(tipo)) {
            etiquetaDestino.setText("Artículo:");
            for (Producto producto : gestorDatos.obtenerProductos()) {
                selectorDestino.addItem(new OpcionDestino(
                    producto.obtenerIdArticulo(),
                    producto.obtenerNombreArticulo()
                        + " (" + producto.obtenerIdArticulo() + ")"
                ));
            }
            for (Servicio servicio : gestorDatos.obtenerServicios()) {
                selectorDestino.addItem(new OpcionDestino(
                    servicio.obtenerIdArticulo(),
                    servicio.obtenerNombreArticulo()
                        + " (" + servicio.obtenerIdArticulo() + ")"
                ));
            }
        } else if (TIPO_CATEGORIA.equals(tipo)) {
            etiquetaDestino.setText("Categoría:");
            for (Categoria categoria : gestorDatos.obtenerCategorias()) {
                selectorDestino.addItem(new OpcionDestino(
                    categoria.obtenerIdCategoria(),
                    categoria.obtenerNombreCategoria()
                        + " (" + categoria.obtenerIdCategoria() + ")"
                ));
            }
        } else {
            etiquetaDestino.setText("Aplicación:");
            selectorDestino.addItem(new OpcionDestino("", "Toda la venta"));
            selectorDestino.setEnabled(false);
        }

        if (selectorDestino.getItemCount() == 0) {
            selectorDestino.addItem(
                new OpcionDestino("", "No hay destinos disponibles")
            );
            selectorDestino.setEnabled(false);
        }
    }

    private void modificarDescuento(int indice) {
        if (indice < 0 || indice >= descuentos.size()) {
            mostrarError("No se encontró el descuento seleccionado.");
            return;
        }

        Descuento descuento = descuentos.get(indice);
        String nombreAnterior = descuento.obtenerNombreDescuento();
        double porcentajeAnterior = descuento.obtenerPorcentajeDescuento();
        JTextField campoNombre = new JTextField(nombreAnterior, 22);
        JTextField campoPorcentaje = new JTextField(
            String.valueOf(porcentajeAnterior),
            22
        );

        JPanel formulario = new JPanel(new GridBagLayout());
        GridBagConstraints restricciones = crearRestriccionesFormulario();
        agregarCampo(formulario, restricciones, 0, "Nombre:", campoNombre);
        agregarCampo(formulario, restricciones, 1, "Porcentaje:", campoPorcentaje);

        while (true) {
            int respuesta = JOptionPane.showConfirmDialog(
                ventanaDescuentos,
                formulario,
                "Modificar descuento",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
            );
            if (respuesta != JOptionPane.OK_OPTION) {
                return;
            }

            String nombre = campoNombre.getText().trim();
            if (nombre.isEmpty()) {
                mostrarError("El nombre del descuento es obligatorio.");
                continue;
            }
            if (existeNombreDescuento(nombre, descuento)) {
                mostrarError("Ya existe otro descuento con ese nombre.");
                continue;
            }

            double porcentaje;
            try {
                porcentaje = Double.parseDouble(campoPorcentaje.getText().trim());
                if (!Double.isFinite(porcentaje) ||
                    porcentaje < 0 || porcentaje > 100) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                mostrarError(
                    "El porcentaje debe ser un número entre 0 y 100."
                );
                continue;
            }

            descuento.establecerNombreDescuento(nombre);
            descuento.establecerPorcentajeDescuento(porcentaje);
            try {
                gestorDatos.guardarDescuentos();
            } catch (ExcepcionEscrituraRepositorio | ExcepcionFormatoRepositorio e) {
                descuento.establecerNombreDescuento(nombreAnterior);
                descuento.establecerPorcentajeDescuento(porcentajeAnterior);
                JOptionPane.showMessageDialog(
                    ventanaDescuentos,
                    "No fue posible guardar los cambios del descuento.\n"
                        + e.getMessage(),
                    "Error al guardar",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            actualizarTabla();
            JOptionPane.showMessageDialog(
                ventanaDescuentos,
                "El descuento se modificó correctamente.",
                "Descuento modificado",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
    }

    private boolean existeNombreDescuento(
        String nombre,
        Descuento descuentoIgnorado
    ) {
        for (Descuento descuento : descuentos) {
            if (descuento != descuentoIgnorado &&
                descuento.obtenerNombreDescuento().equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }

    private String generarIdDescuento() {
        int consecutivo = 1;
        while (true) {
            String id = String.format(Locale.ROOT, "DES%03d", consecutivo++);
            boolean existe = false;
            for (Descuento descuento : descuentos) {
                if (descuento.obtenerIdDescuento().equalsIgnoreCase(id)) {
                    existe = true;
                    break;
                }
            }
            if (!existe) {
                return id;
            }
        }
    }

    private GridBagConstraints crearRestriccionesFormulario() {
        GridBagConstraints restricciones = new GridBagConstraints();
        restricciones.insets = new Insets(5, 5, 5, 5);
        restricciones.anchor = GridBagConstraints.WEST;
        restricciones.fill = GridBagConstraints.HORIZONTAL;
        return restricciones;
    }

    private void agregarCampo(
        JPanel formulario,
        GridBagConstraints restricciones,
        int fila,
        String etiqueta,
        Component campo
    ) {
        restricciones.gridx = 0;
        restricciones.gridy = fila;
        formulario.add(new JLabel(etiqueta), restricciones);
        restricciones.gridx = 1;
        formulario.add(campo, restricciones);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(
            ventanaDescuentos,
            mensaje,
            "Validación",
            JOptionPane.WARNING_MESSAGE
        );
    }

    private static class OpcionDestino {
        private final String id;
        private final String etiqueta;

        private OpcionDestino(String id, String etiqueta) {
            this.id = id;
            this.etiqueta = etiqueta;
        }

        @Override
        public String toString() {
            return etiqueta;
        }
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
