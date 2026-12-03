
package codigoFuente.controlador;
import codigoFuente.modelo.Categoria;
import codigoFuente.excepcion.repositorio.ExcepcionEscrituraRepositorio;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.vista.VentanaAdministrarCategorias;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Locale;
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
        ventana.obtenerBotonRegistrar().addActionListener(e -> registrarCategoria());
        ventana.obtenerBotonAnterior().addActionListener(e -> cambiarPagina(-1));
        ventana.obtenerBotonSiguiente().addActionListener(e -> cambiarPagina(1));
        ventana.obtenerBotonMenuPrincipal().addActionListener(e -> regresarMenuPrincipal());
        ventana.establecerAccionModificar(this::modificarCategoria);
    }
    private void registrarCategoria() {
        JTextField campoNombre = new JTextField(24);
        JTextArea campoDescripcion = new JTextArea(4, 24);
        campoDescripcion.setLineWrap(true);
        campoDescripcion.setWrapStyleWord(true);

        JPanel formulario = new JPanel(new GridBagLayout());
        GridBagConstraints restricciones = new GridBagConstraints();
        restricciones.insets = new Insets(5, 5, 5, 5);
        restricciones.anchor = GridBagConstraints.WEST;
        restricciones.fill = GridBagConstraints.HORIZONTAL;

        restricciones.gridx = 0;
        restricciones.gridy = 0;
        formulario.add(new JLabel("Nombre:"), restricciones);
        restricciones.gridx = 1;
        formulario.add(campoNombre, restricciones);
        restricciones.gridx = 0;
        restricciones.gridy = 1;
        formulario.add(new JLabel("Descripción:"), restricciones);
        restricciones.gridx = 1;
        formulario.add(new JScrollPane(campoDescripcion), restricciones);

        while (true) {
            int respuesta = JOptionPane.showConfirmDialog(
                ventana,
                formulario,
                "Registrar categoría",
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
                    "El nombre de la categoría es obligatorio.",
                    "Dato requerido",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }
            if (existeCategoriaConNombre(nombre, null)) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "Ya existe una categoría con ese nombre.",
                    "Categoría duplicada",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            Categoria categoria = new Categoria(
                generarIdCategoria(),
                nombre,
                campoDescripcion.getText().trim()
            );
            List<Categoria> categorias = gestorDatos.obtenerCategorias();
            categorias.add(categoria);
            try {
                gestorDatos.guardarCategorias();
            } catch (ExcepcionEscrituraRepositorio e) {
                categorias.remove(categoria);
                JOptionPane.showMessageDialog(
                    ventana,
                    "No fue posible guardar la categoría.\n" + e.getMessage(),
                    "Error al guardar",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            paginaActual = (categorias.size() - 1) / REGISTROS_POR_PAGINA;
            actualizarVista();
            JOptionPane.showMessageDialog(
                ventana,
                "La categoría se registró correctamente.",
                "Categoría registrada",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
    }
    private void modificarCategoria(int fila) {
        List<Categoria> categorias = gestorDatos.obtenerCategorias();
        int indiceCategoria = paginaActual * REGISTROS_POR_PAGINA + fila;
        if (fila < 0 || indiceCategoria >= categorias.size()) {
            JOptionPane.showMessageDialog(
                ventana,
                "No se encontró la categoría seleccionada.",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        Categoria categoria = categorias.get(indiceCategoria);
        String nombreAnterior = categoria.obtenerNombreCategoria();
        String descripcionAnterior = categoria.obtenerDescripcionCategoria();
        JTextField campoNombre = new JTextField(nombreAnterior, 24);
        JTextArea campoDescripcion = new JTextArea(descripcionAnterior, 4, 24);
        campoDescripcion.setLineWrap(true);
        campoDescripcion.setWrapStyleWord(true);

        JPanel formulario = new JPanel(new GridBagLayout());
        GridBagConstraints restricciones = new GridBagConstraints();
        restricciones.insets = new Insets(5, 5, 5, 5);
        restricciones.anchor = GridBagConstraints.WEST;
        restricciones.fill = GridBagConstraints.HORIZONTAL;

        restricciones.gridx = 0;
        restricciones.gridy = 0;
        formulario.add(new JLabel("Nombre:"), restricciones);
        restricciones.gridx = 1;
        formulario.add(campoNombre, restricciones);
        restricciones.gridx = 0;
        restricciones.gridy = 1;
        formulario.add(new JLabel("Descripción:"), restricciones);
        restricciones.gridx = 1;
        formulario.add(new JScrollPane(campoDescripcion), restricciones);

        while (true) {
            int respuesta = JOptionPane.showConfirmDialog(
                ventana,
                formulario,
                "Modificar categoría",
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
                    "El nombre de la categoría es obligatorio.",
                    "Dato requerido",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }
            if (existeCategoriaConNombre(nombre, categoria)) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "Ya existe otra categoría con ese nombre.",
                    "Categoría duplicada",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            categoria.establecerNombreCategoria(nombre);
            categoria.establecerDescripcionCategoria(campoDescripcion.getText().trim());
            try {
                gestorDatos.guardarCategorias();
            } catch (ExcepcionEscrituraRepositorio e) {
                categoria.establecerNombreCategoria(nombreAnterior);
                categoria.establecerDescripcionCategoria(descripcionAnterior);
                JOptionPane.showMessageDialog(
                    ventana,
                    "No fue posible guardar los cambios de la categoría.\n" + e.getMessage(),
                    "Error al guardar",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            actualizarVista();
            JOptionPane.showMessageDialog(
                ventana,
                "La categoría se modificó correctamente.",
                "Categoría modificada",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
    }
    private boolean existeCategoriaConNombre(String nombre, Categoria categoriaIgnorada) {
        for (Categoria categoria : gestorDatos.obtenerCategorias()) {
            if (categoria != categoriaIgnorada &&
                categoria.obtenerNombreCategoria().equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }
    private String generarIdCategoria() {
        int consecutivo = 1;
        while (true) {
            String id = String.format(Locale.ROOT, "CAT%03d", consecutivo++);
            boolean existe = false;
            for (Categoria categoria : gestorDatos.obtenerCategorias()) {
                if (categoria.obtenerIdCategoria().equalsIgnoreCase(id)) {
                    existe = true;
                    break;
                }
            }
            if (!existe) {
                return id;
            }
        }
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
