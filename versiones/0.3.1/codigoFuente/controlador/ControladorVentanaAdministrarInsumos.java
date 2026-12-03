
package codigoFuente.controlador;
import codigoFuente.excepcion.repositorio.ExcepcionEscrituraRepositorio;
import codigoFuente.modelo.Insumo;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.vista.VentanaAdministrarInsumos;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Locale;
public class ControladorVentanaAdministrarInsumos {
    private static final int REGISTROS_POR_PAGINA = 8;
    private final GestorDatos gestorDatos;
    private final VentanaAdministrarInsumos ventana;
    private int paginaActual = 0;
    public ControladorVentanaAdministrarInsumos(GestorDatos gestorDatos) {
        this.gestorDatos = gestorDatos;
        ventana = new VentanaAdministrarInsumos();
        configurarEventos();
        actualizarVista();
    }
    private void configurarEventos() {
        ventana.obtenerBotonRegistrar().addActionListener(e -> registrarInsumo());
        ventana.obtenerBotonAnterior().addActionListener(e -> cambiarPagina(-1));
        ventana.obtenerBotonSiguiente().addActionListener(e -> cambiarPagina(1));
        ventana.obtenerBotonMenuPrincipal().addActionListener(e -> regresarMenuPrincipal());
        ventana.establecerAccionModificar(this::modificarInsumo);
    }
    private void registrarInsumo() {
        JTextField campoNombre = new JTextField(22);
        JTextArea campoDescripcion = new JTextArea(3, 22);
        JTextField campoCantidad = new JTextField("0", 22);
        JTextField campoUnidad = new JTextField(22);
        JTextField campoCosto = new JTextField("0", 22);
        campoDescripcion.setLineWrap(true);
        campoDescripcion.setWrapStyleWord(true);

        JPanel formulario = new JPanel(new GridBagLayout());
        GridBagConstraints restricciones = crearRestriccionesFormulario();
        agregarCampo(formulario, restricciones, 0, "Nombre:", campoNombre);
        agregarCampo(formulario, restricciones, 1, "Descripción:", new JScrollPane(campoDescripcion));
        agregarCampo(formulario, restricciones, 2, "Cantidad inicial:", campoCantidad);
        agregarCampo(formulario, restricciones, 3, "Unidad de medida:", campoUnidad);
        agregarCampo(formulario, restricciones, 4, "Costo por unidad:", campoCosto);

        while (true) {
            int respuesta = JOptionPane.showConfirmDialog(
                ventana,
                formulario,
                "Registrar insumo",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
            );
            if (respuesta != JOptionPane.OK_OPTION) {
                return;
            }

            String nombre = campoNombre.getText().trim();
            String unidad = campoUnidad.getText().trim();
            if (nombre.isEmpty() || unidad.isEmpty()) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "El nombre y la unidad de medida son obligatorios.",
                    "Datos requeridos",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }
            if (existeInsumoConNombre(nombre, null)) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "Ya existe un insumo con ese nombre.",
                    "Insumo duplicado",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            double cantidad;
            double costo;
            try {
                cantidad = Double.parseDouble(campoCantidad.getText().trim());
                costo = Double.parseDouble(campoCosto.getText().trim());
                if (!Double.isFinite(cantidad) || cantidad < 0 ||
                    !Double.isFinite(costo) || costo < 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "La cantidad y el costo deben ser números válidos iguales o mayores que cero.",
                    "Datos inválidos",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            Insumo insumo = new Insumo(
                generarIdInsumo(),
                nombre,
                campoDescripcion.getText().trim(),
                cantidad,
                unidad,
                costo
            );
            List<Insumo> insumos = gestorDatos.obtenerInsumos();
            insumos.add(insumo);
            try {
                gestorDatos.guardarInsumos();
            } catch (ExcepcionEscrituraRepositorio e) {
                insumos.remove(insumo);
                JOptionPane.showMessageDialog(
                    ventana,
                    "No fue posible guardar el insumo.\n" + e.getMessage(),
                    "Error al guardar",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            paginaActual = (insumos.size() - 1) / REGISTROS_POR_PAGINA;
            actualizarVista();
            JOptionPane.showMessageDialog(
                ventana,
                "El insumo se registró correctamente.",
                "Insumo registrado",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
    }
    private void modificarInsumo(int fila) {
        List<Insumo> insumos = gestorDatos.obtenerInsumos();
        int indiceInsumo = paginaActual * REGISTROS_POR_PAGINA + fila;
        if (fila < 0 || indiceInsumo >= insumos.size()) {
            JOptionPane.showMessageDialog(
                ventana,
                "No se encontró el insumo seleccionado.",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        Insumo insumo = insumos.get(indiceInsumo);
        String nombreAnterior = insumo.obtenerNombreInsumo();
        String descripcionAnterior = insumo.obtenerDescripcionInsumo();
        double cantidadAnterior = insumo.obtenerCantidadInsumo();
        JTextField campoNombre = new JTextField(nombreAnterior, 22);
        JTextArea campoDescripcion = new JTextArea(descripcionAnterior, 4, 22);
        JTextField campoCantidad = new JTextField(String.valueOf(cantidadAnterior), 22);
        campoDescripcion.setLineWrap(true);
        campoDescripcion.setWrapStyleWord(true);

        JPanel formulario = new JPanel(new GridBagLayout());
        GridBagConstraints restricciones = crearRestriccionesFormulario();
        agregarCampo(formulario, restricciones, 0, "Nombre:", campoNombre);
        agregarCampo(formulario, restricciones, 1, "Descripción:", new JScrollPane(campoDescripcion));
        agregarCampo(formulario, restricciones, 2, "Cantidad:", campoCantidad);

        while (true) {
            int respuesta = JOptionPane.showConfirmDialog(
                ventana,
                formulario,
                "Modificar insumo",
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
                    "El nombre del insumo es obligatorio.",
                    "Dato requerido",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }
            if (existeInsumoConNombre(nombre, insumo)) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "Ya existe otro insumo con ese nombre.",
                    "Insumo duplicado",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            double cantidad;
            try {
                cantidad = Double.parseDouble(campoCantidad.getText().trim());
                if (!Double.isFinite(cantidad) || cantidad < 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    ventana,
                    "La cantidad debe ser un número válido igual o mayor que cero.",
                    "Cantidad inválida",
                    JOptionPane.WARNING_MESSAGE
                );
                continue;
            }

            insumo.establecerNombreInsumo(nombre);
            insumo.establecerDescripcionInsumo(campoDescripcion.getText().trim());
            insumo.establecerCantidadInsumo(cantidad);
            try {
                gestorDatos.guardarInsumos();
            } catch (ExcepcionEscrituraRepositorio e) {
                insumo.establecerNombreInsumo(nombreAnterior);
                insumo.establecerDescripcionInsumo(descripcionAnterior);
                insumo.establecerCantidadInsumo(cantidadAnterior);
                JOptionPane.showMessageDialog(
                    ventana,
                    "No fue posible guardar los cambios del insumo.\n" + e.getMessage(),
                    "Error al guardar",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            actualizarVista();
            JOptionPane.showMessageDialog(
                ventana,
                "El insumo se modificó correctamente.",
                "Insumo modificado",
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
    private boolean existeInsumoConNombre(String nombre, Insumo insumoIgnorado) {
        for (Insumo insumo : gestorDatos.obtenerInsumos()) {
            if (insumo != insumoIgnorado &&
                insumo.obtenerNombreInsumo().equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }
    private String generarIdInsumo() {
        int consecutivo = 1;
        while (true) {
            String id = String.format(Locale.ROOT, "INS%03d", consecutivo++);
            boolean existe = false;
            for (Insumo insumo : gestorDatos.obtenerInsumos()) {
                if (insumo.obtenerIdInsumo().equalsIgnoreCase(id)) {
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
        List<Insumo> insumos = gestorDatos.obtenerInsumos();
        int totalPaginas = (int) Math.ceil((double) insumos.size() / REGISTROS_POR_PAGINA);
        if (totalPaginas > 0 && paginaActual >= totalPaginas) paginaActual = totalPaginas - 1;
        int inicio = paginaActual * REGISTROS_POR_PAGINA;
        int fin = Math.min(inicio + REGISTROS_POR_PAGINA, insumos.size());
        ventana.mostrarInsumos(insumos.subList(inicio, fin));
        ventana.actualizarPaginacion(paginaActual > 0, paginaActual < totalPaginas - 1, paginaActual, totalPaginas);
    }
    private void cambiarPagina(int cambio) {
        paginaActual += cambio;
        actualizarVista();
    }
    private void regresarMenuPrincipal() {
        new ControladorVentanaPrincipal(gestorDatos).iniciar();
        ventana.dispose();
    }
    public void iniciar() {
        ventana.setVisible(true);
    }
}
