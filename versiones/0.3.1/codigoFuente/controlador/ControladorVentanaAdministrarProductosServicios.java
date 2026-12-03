
package codigoFuente.controlador;

import codigoFuente.excepcion.repositorio.ExcepcionEscrituraRepositorio;
import codigoFuente.modelo.Categoria;
import codigoFuente.modelo.Insumo;
import codigoFuente.modelo.articulo.Producto;
import codigoFuente.modelo.articulo.Servicio;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.vista.VentanaAdministrarProductosServicios;
import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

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
        if (mostrandoProductos) {
            registrarProducto();
            return;
        }
        registrarServicio();
    }

    private void registrarProducto() {
        List<Categoria> categorias = gestorDatos.obtenerCategorias();
        if (categorias.isEmpty()) {
            JOptionPane.showMessageDialog(
                ventana,
                "Debes registrar al menos una categoría antes de crear un producto.",
                "Categorías no disponibles",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        JTextField campoNombre = new JTextField(22);
        JTextArea campoDescripcion = new JTextArea(3, 22);
        JTextField campoCodigo = new JTextField(generarCodigoProducto(), 22);
        JComboBox<Categoria> selectorCategoria =
            new JComboBox<>(categorias.toArray(new Categoria[0]));
        JTextField campoCantidad = new JTextField("0", 22);
        JTextField campoPrecio = new JTextField("0", 22);
        campoDescripcion.setLineWrap(true);
        campoDescripcion.setWrapStyleWord(true);
        selectorCategoria.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                JList<?> lista,
                Object valor,
                int indice,
                boolean seleccionado,
                boolean tieneFoco
            ) {
                super.getListCellRendererComponent(
                    lista, valor, indice, seleccionado, tieneFoco
                );
                if (valor instanceof Categoria) {
                    Categoria categoria = (Categoria) valor;
                    setText(
                        categoria.obtenerNombreCategoria()
                            + " (" + categoria.obtenerIdCategoria() + ")"
                    );
                }
                return this;
            }
        });

        JPanel formulario = new JPanel(new GridBagLayout());
        GridBagConstraints restricciones = crearRestriccionesFormulario();
        agregarCampo(formulario, restricciones, 0, "Nombre:", campoNombre);
        agregarCampo(formulario, restricciones, 1, "Descripción:", new JScrollPane(campoDescripcion));
        agregarCampo(formulario, restricciones, 2, "Código de producto:", campoCodigo);
        agregarCampo(formulario, restricciones, 3, "Categoría:", selectorCategoria);
        agregarCampo(formulario, restricciones, 4, "Cantidad inicial:", campoCantidad);
        agregarCampo(formulario, restricciones, 5, "Precio:", campoPrecio);

        while (true) {
            int respuesta = JOptionPane.showConfirmDialog(
                ventana,
                formulario,
                "Registrar producto",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
            );
            if (respuesta != JOptionPane.OK_OPTION) {
                return;
            }

            String nombre = campoNombre.getText().trim();
            String codigo = campoCodigo.getText().trim();
            Categoria categoria = (Categoria) selectorCategoria.getSelectedItem();
            if (nombre.isEmpty() || codigo.isEmpty() || categoria == null) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "El nombre, el código de producto y la categoría son obligatorios.",
                    "Datos requeridos",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }
            if (existeNombreProducto(nombre, null)) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "Ya existe un producto con ese nombre.",
                    "Producto duplicado",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }
            if (existeCodigoProducto(codigo, null)) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "Ya existe un producto con ese código.",
                    "Código duplicado",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            int cantidad;
            double precio;
            try {
                cantidad = Integer.parseInt(campoCantidad.getText().trim());
                precio = Double.parseDouble(campoPrecio.getText().trim());
                if (cantidad < 0 || !Double.isFinite(precio) || precio < 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "La cantidad debe ser un entero no negativo y el precio un número igual o mayor que cero.",
                    "Datos inválidos",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            Producto producto = new Producto(
                generarIdArticulo(),
                nombre,
                campoDescripcion.getText().trim(),
                precio,
                true,
                codigo,
                cantidad,
                categoria
            );
            List<Producto> productos = gestorDatos.obtenerProductos();
            productos.add(producto);
            try {
                gestorDatos.guardarProductos();
            } catch (ExcepcionEscrituraRepositorio e) {
                productos.remove(producto);
                JOptionPane.showMessageDialog(
                    ventana,
                    "No fue posible guardar el producto.\n" + e.getMessage(),
                    "Error al guardar",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            paginaActual = (productos.size() - 1) / REGISTROS_POR_PAGINA;
            actualizarVista();
            JOptionPane.showMessageDialog(
                ventana,
                "El producto se registró correctamente.",
                "Producto registrado",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
    }

    private void registrarServicio() {
        JTextField campoNombre = new JTextField(22);
        JTextArea campoDescripcion = new JTextArea(3, 22);
        JTextField campoPrecio = new JTextField("0", 22);
        campoDescripcion.setLineWrap(true);
        campoDescripcion.setWrapStyleWord(true);

        JPanel formulario = new JPanel(new GridBagLayout());
        GridBagConstraints restricciones = crearRestriccionesFormulario();
        agregarCampo(formulario, restricciones, 0, "Nombre:", campoNombre);
        agregarCampo(formulario, restricciones, 1, "Descripción:", new JScrollPane(campoDescripcion));
        agregarCampo(formulario, restricciones, 2, "Precio:", campoPrecio);

        List<Insumo> insumos = gestorDatos.obtenerInsumos();
        Map<String, JTextField> camposConsumo = new HashMap<>();
        JPanel panelConsumo = new JPanel(new GridBagLayout());
        GridBagConstraints restriccionesConsumo = crearRestriccionesFormulario();
        restriccionesConsumo.insets = new Insets(2, 5, 2, 5);
        int filaConsumo = 0;
        for (Insumo insumo : insumos) {
            JTextField campoCantidad = new JTextField("0", 10);
            camposConsumo.put(insumo.obtenerIdInsumo(), campoCantidad);
            agregarCampo(
                panelConsumo,
                restriccionesConsumo,
                filaConsumo++,
                insumo.obtenerNombreInsumo()
                    + " (" + insumo.obtenerUnidadDeMedidaInsumo() + "):",
                campoCantidad
            );
        }
        if (insumos.isEmpty()) {
            panelConsumo.add(new JLabel("No hay insumos registrados."));
        }

        JScrollPane scrollConsumo = new JScrollPane(panelConsumo);
        scrollConsumo.setPreferredSize(new Dimension(420, 170));
        agregarCampo(
            formulario,
            restricciones,
            3,
            "Consumo de insumos:",
            scrollConsumo
        );

        while (true) {
            int respuesta = JOptionPane.showConfirmDialog(
                ventana,
                formulario,
                "Registrar servicio",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
            );
            if (respuesta != JOptionPane.OK_OPTION) {
                return;
            }

            String nombre = campoNombre.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "El nombre del servicio es obligatorio.",
                    "Dato requerido",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }
            if (existeNombreServicio(nombre, null)) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "Ya existe un servicio con ese nombre.",
                    "Servicio duplicado",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            double precio;
            try {
                precio = Double.parseDouble(campoPrecio.getText().trim());
                if (!Double.isFinite(precio) || precio < 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "El precio debe ser un número válido igual o mayor que cero.",
                    "Precio inválido",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            Map<String, Double> consumo = new HashMap<>();
            boolean consumoValido = true;
            for (Map.Entry<String, JTextField> campo : camposConsumo.entrySet()) {
                String valor = campo.getValue().getText().trim();
                if (valor.isEmpty()) {
                    continue;
                }
                try {
                    double cantidad = Double.parseDouble(valor);
                    if (!Double.isFinite(cantidad) || cantidad < 0) {
                        throw new NumberFormatException();
                    }
                    if (cantidad > 0) {
                        consumo.put(campo.getKey(), cantidad);
                    }
                } catch (NumberFormatException e) {
                    consumoValido = false;
                    break;
                }
            }
            if (!consumoValido) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "Las cantidades de consumo deben ser números válidos iguales o mayores que cero.",
                    "Consumo inválido",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            Servicio servicio = new Servicio(
                generarIdArticulo(),
                nombre,
                campoDescripcion.getText().trim(),
                precio,
                true,
                consumo
            );
            List<Servicio> servicios = gestorDatos.obtenerServicios();
            servicios.add(servicio);
            try {
                gestorDatos.guardarServicios();
            } catch (ExcepcionEscrituraRepositorio e) {
                servicios.remove(servicio);
                JOptionPane.showMessageDialog(
                    ventana,
                    "No fue posible guardar el servicio.\n" + e.getMessage(),
                    "Error al guardar",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            paginaActual = (servicios.size() - 1) / REGISTROS_POR_PAGINA;
            actualizarVista();
            JOptionPane.showMessageDialog(
                ventana,
                "El servicio se registró correctamente.",
                "Servicio registrado",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
    }

    private void modificarRegistro(int indice) {
        if (mostrandoProductos) {
            List<Producto> productos = gestorDatos.obtenerProductos();

            if (indice >= 0 && indice < productos.size()) {
                modificarProducto(productos.get(indice));
            }
        } else {
            List<Servicio> servicios = gestorDatos.obtenerServicios();

            if (indice >= 0 && indice < servicios.size()) {
                modificarServicio(servicios.get(indice));
            }
        }
    }

    private void modificarServicio(Servicio servicio) {
        String nombreAnterior = servicio.obtenerNombreArticulo();
        double precioAnterior = servicio.obtenerPrecioArticulo();
        JTextField campoNombre = new JTextField(nombreAnterior, 22);
        JTextField campoPrecio = new JTextField(
            String.valueOf(precioAnterior), 22
        );

        JPanel formulario = new JPanel(new GridBagLayout());
        GridBagConstraints restricciones = crearRestriccionesFormulario();
        agregarCampo(formulario, restricciones, 0, "Nombre:", campoNombre);
        agregarCampo(formulario, restricciones, 1, "Precio:", campoPrecio);

        while (true) {
            int respuesta = JOptionPane.showConfirmDialog(
                ventana,
                formulario,
                "Modificar servicio",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
            );
            if (respuesta != JOptionPane.OK_OPTION) {
                return;
            }

            String nombre = campoNombre.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "El nombre del servicio es obligatorio.",
                    "Dato requerido",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }
            if (existeNombreServicio(nombre, servicio)) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "Ya existe otro servicio con ese nombre.",
                    "Servicio duplicado",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            double precio;
            try {
                precio = Double.parseDouble(campoPrecio.getText().trim());
                if (!Double.isFinite(precio) || precio < 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "El precio debe ser un número válido igual o mayor que cero.",
                    "Precio inválido",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            servicio.establecerNombreArticulo(nombre);
            servicio.establecerPrecioArticulo(precio);
            try {
                gestorDatos.guardarServicios();
            } catch (ExcepcionEscrituraRepositorio e) {
                servicio.establecerNombreArticulo(nombreAnterior);
                servicio.establecerPrecioArticulo(precioAnterior);
                JOptionPane.showMessageDialog(
                    ventana,
                    "No fue posible guardar los cambios del servicio.\n" + e.getMessage(),
                    "Error al guardar",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            actualizarVista();
            JOptionPane.showMessageDialog(
                ventana,
                "El servicio se modificó correctamente.",
                "Servicio modificado",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
    }

    private void modificarProducto(Producto producto) {
        String nombreAnterior = producto.obtenerNombreArticulo();
        int cantidadAnterior = producto.obtenerCantidadProducto();
        double precioAnterior = producto.obtenerPrecioArticulo();
        boolean estadoAnterior = producto.obtenerEstaActivoArticulo();
        JTextField campoNombre = new JTextField(nombreAnterior, 22);
        JTextField campoCantidad = new JTextField(
            String.valueOf(cantidadAnterior), 22
        );
        JTextField campoPrecio = new JTextField(
            String.valueOf(precioAnterior), 22
        );
        JCheckBox casillaActivo = new JCheckBox(
            "Producto activo",
            estadoAnterior
        );

        JPanel formulario = new JPanel(new GridBagLayout());
        GridBagConstraints restricciones = crearRestriccionesFormulario();
        agregarCampo(formulario, restricciones, 0, "Nombre:", campoNombre);
        agregarCampo(formulario, restricciones, 1, "Cantidad:", campoCantidad);
        agregarCampo(formulario, restricciones, 2, "Precio:", campoPrecio);
        agregarCampo(formulario, restricciones, 3, "Estado:", casillaActivo);

        while (true) {
            int respuesta = JOptionPane.showConfirmDialog(
                ventana,
                formulario,
                "Modificar producto",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
            );
            if (respuesta != JOptionPane.OK_OPTION) {
                return;
            }

            String nombre = campoNombre.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "El nombre del producto es obligatorio.",
                    "Dato requerido",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }
            if (existeNombreProducto(nombre, producto)) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "Ya existe otro producto con ese nombre.",
                    "Producto duplicado",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            int cantidad;
            double precio;
            try {
                cantidad = Integer.parseInt(campoCantidad.getText().trim());
                precio = Double.parseDouble(campoPrecio.getText().trim());
                if (cantidad < 0 || !Double.isFinite(precio) || precio < 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "La cantidad debe ser un entero no negativo y el precio un número igual o mayor que cero.",
                    "Datos inválidos",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            producto.establecerNombreArticulo(nombre);
            producto.establecerCantidadProducto(cantidad);
            producto.establecerPrecioArticulo(precio);
            producto.establecerEstaActivoArticulo(casillaActivo.isSelected());
            try {
                gestorDatos.guardarProductos();
            } catch (ExcepcionEscrituraRepositorio e) {
                producto.establecerNombreArticulo(nombreAnterior);
                producto.establecerCantidadProducto(cantidadAnterior);
                producto.establecerPrecioArticulo(precioAnterior);
                producto.establecerEstaActivoArticulo(estadoAnterior);
                JOptionPane.showMessageDialog(
                    ventana,
                    "No fue posible guardar los cambios del producto.\n" + e.getMessage(),
                    "Error al guardar",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            actualizarVista();
            JOptionPane.showMessageDialog(
                ventana,
                "El producto se modificó correctamente.",
                "Producto modificado",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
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

    private boolean existeNombreProducto(String nombre, Producto productoIgnorado) {
        for (Producto producto : gestorDatos.obtenerProductos()) {
            if (producto != productoIgnorado &&
                producto.obtenerNombreArticulo().equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }

    private boolean existeCodigoProducto(String codigo, Producto productoIgnorado) {
        for (Producto producto : gestorDatos.obtenerProductos()) {
            if (producto != productoIgnorado &&
                producto.obtenerCodigoProducto().equalsIgnoreCase(codigo)) {
                return true;
            }
        }
        return false;
    }

    private boolean existeNombreServicio(String nombre, Servicio servicioIgnorado) {
        for (Servicio servicio : gestorDatos.obtenerServicios()) {
            if (servicio != servicioIgnorado &&
                servicio.obtenerNombreArticulo().equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }

    private String generarIdArticulo() {
        int consecutivo = 1;
        while (true) {
            String id = String.format(Locale.ROOT, "ART%03d", consecutivo++);
            boolean existe = false;
            for (Producto producto : gestorDatos.obtenerProductos()) {
                if (producto.obtenerIdArticulo().equalsIgnoreCase(id)) {
                    existe = true;
                    break;
                }
            }
            if (!existe) {
                for (Servicio servicio : gestorDatos.obtenerServicios()) {
                    if (servicio.obtenerIdArticulo().equalsIgnoreCase(id)) {
                        existe = true;
                        break;
                    }
                }
            }
            if (!existe) {
                return id;
            }
        }
    }

    private String generarCodigoProducto() {
        int consecutivo = 1;
        while (true) {
            String codigo = String.format(Locale.ROOT, "PROD%03d", consecutivo++);
            if (!existeCodigoProducto(codigo, null)) {
                return codigo;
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
