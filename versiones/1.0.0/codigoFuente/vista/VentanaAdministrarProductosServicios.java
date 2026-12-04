package codigoFuente.vista;

import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.function.IntConsumer;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

import codigoFuente.modelo.articulo.Producto;
import codigoFuente.modelo.articulo.Servicio;
import codigoFuente.utilidades.ConfiguracionSistema;

public class VentanaAdministrarProductosServicios extends JFrame {
    private JButton botonProductos;
    private JButton botonServicios;
    private JButton botonRegistrar;
    private JButton botonMenuPrincipal;
    private JButton botonAnterior;
    private JButton botonSiguiente;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JLabel etiquetaPagina;
    private IntConsumer accionModificar;
    private boolean estaEnServicio;

    public VentanaAdministrarProductosServicios() {
        configurarVentana();
        inicializarComponentes();
    }

    public void configurarVentana() {
        setTitle(ConfiguracionSistema.NOMBRE_SISTEMA);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setMinimumSize(new Dimension(900, 650));
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
    }

    public void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(ConfiguracionSistema.COLOR_FONDO);
        panelPrincipal.add(crearEncabezado(), BorderLayout.NORTH);
        panelPrincipal.add(crearContenido(), BorderLayout.CENTER);
        setContentPane(panelPrincipal);
    }

    public JPanel crearEncabezado() {
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(ConfiguracionSistema.COLOR_PRINCIPAL);
        encabezado.setBorder(new EmptyBorder(20, 40, 20, 40));
        JLabel titulo = new JLabel("Administrar Productos y Servicios");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 23));
        titulo.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);
        JLabel nombreSistema = new JLabel(ConfiguracionSistema.NOMBRE_SISTEMA);
        nombreSistema.setFont(new Font("SansSerif", Font.BOLD, 23));
        nombreSistema.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);
        encabezado.add(titulo, BorderLayout.WEST);
        encabezado.add(nombreSistema, BorderLayout.EAST);
        return encabezado;
    }

    public JPanel crearContenido() {
        JPanel contenido = new JPanel(new BorderLayout());
        contenido.setBackground(ConfiguracionSistema.COLOR_FONDO);
        contenido.setBorder(new EmptyBorder(20, 45, 25, 45));
        JPanel panelAdministrador = new JPanel(new BorderLayout(0, 15));
        panelAdministrador.setBackground(Color.WHITE);
        panelAdministrador.setBorder(BorderFactory.createCompoundBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 2, true), new EmptyBorder(0, 0, 15, 0)));
        panelAdministrador.add(crearSelectorSeccion(), BorderLayout.NORTH);
        panelAdministrador.add(crearAreaTabla(), BorderLayout.CENTER);
        contenido.add(panelAdministrador, BorderLayout.CENTER);
        return contenido;
    }

    public JPanel crearSelectorSeccion() {
        JPanel selector = new JPanel(new GridLayout(1, 2, 3, 0));
        selector.setBackground(ConfiguracionSistema.COLOR_9);
        selector.setBorder(new EmptyBorder(0, 0, 3, 0));
        botonProductos = crearBotonSeccion("Productos");
        botonServicios = crearBotonSeccion("Servicios");
        selector.add(botonProductos);
        selector.add(botonServicios);
        return selector;
    }

    public JButton crearBotonSeccion(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.BOLD, 21));
        boton.setForeground(ConfiguracionSistema.COLOR_10);
        boton.setBackground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(new MatteBorder(0, 0, 2, 0, ConfiguracionSistema.COLOR_9));
        agregarEfectoHover(boton);
        return boton;
    }

    public JPanel crearAreaTabla() {
        JPanel area = new JPanel(new BorderLayout(15, 15));
        area.setBackground(Color.WHITE);
        area.setBorder(new EmptyBorder(0, 12, 0, 12));
        area.add(crearBarraAcciones(), BorderLayout.NORTH);
        area.add(crearPanelTabla(), BorderLayout.CENTER);
        return area;
    }

    public JPanel crearBarraAcciones() {
        JPanel barra = new JPanel(new BorderLayout());
        barra.setBackground(Color.WHITE);
        barra.setBorder(new EmptyBorder(0, 70, 0, 70));
        botonRegistrar = crearBotonAccion("Registrar", 220, 52);
        botonMenuPrincipal = crearBotonAccion("Menú principal", 220, 52);
        barra.add(botonRegistrar, BorderLayout.WEST);
        barra.add(botonMenuPrincipal, BorderLayout.EAST);
        return barra;
    }

    public JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setBackground(Color.WHITE);
        botonAnterior = crearBotonFlecha("←");
        botonSiguiente = crearBotonFlecha("→");
        modeloTabla = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                if (estaEnServicio) {
                    return columna == 2;
                }
                return columna == 4;
            }
        };
        tabla = new JTable(modeloTabla);
        configurarTabla();
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 2, true));
        scroll.getViewport().setBackground(Color.WHITE);
        JPanel panelCentro = new JPanel(new BorderLayout(0, 5));
        panelCentro.setBackground(Color.WHITE);
        panelCentro.add(scroll, BorderLayout.CENTER);
        etiquetaPagina = new JLabel("", SwingConstants.CENTER);
        etiquetaPagina.setFont(new Font("SansSerif", Font.PLAIN, 13));
        etiquetaPagina.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        panelCentro.add(etiquetaPagina, BorderLayout.SOUTH);
        panel.add(botonAnterior, BorderLayout.WEST);
        panel.add(panelCentro, BorderLayout.CENTER);
        panel.add(botonSiguiente, BorderLayout.EAST);
        return panel;
    }

    public void configurarTabla() {
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 17));
        tabla.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        tabla.setBackground(Color.WHITE);
        tabla.setRowHeight(58);
        tabla.setFillsViewportHeight(true);
        tabla.setShowGrid(true);
        tabla.setGridColor(ConfiguracionSistema.COLOR_5);
        tabla.setIntercellSpacing(new Dimension(1, 1));
        tabla.setSelectionBackground(ConfiguracionSistema.COLOR_2);
        tabla.setSelectionForeground(ConfiguracionSistema.COLOR_11);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tabla.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 18));
        tabla.getTableHeader().setBackground(ConfiguracionSistema.COLOR_3);
        tabla.getTableHeader().setForeground(ConfiguracionSistema.COLOR_11);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.getTableHeader().setResizingAllowed(false);
        tabla.getTableHeader().setBorder(new MatteBorder(0, 0, 2, 0, ConfiguracionSistema.COLOR_9));
    }

    public JButton crearBotonAccion(String texto, int ancho, int alto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.PLAIN, 17));
        boton.setForeground(ConfiguracionSistema.COLOR_10);
        boton.setBackground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(new LineBorder(ConfiguracionSistema.COLOR_10, 2, true));
        boton.setPreferredSize(new Dimension(ancho, alto));
        agregarEfectoHover(boton);
        return boton;
    }

    public JButton crearBotonFlecha(String texto) {
        JButton boton = crearBotonAccion(texto, 50, 55);
        boton.setFont(new Font("SansSerif", Font.BOLD, 25));
        return boton;
    }

    public void agregarEfectoHover(JButton boton) {
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (boton.isEnabled()) {
                    boton.setBackground(ConfiguracionSistema.COLOR_3);
                    if (boton.getBorder() instanceof LineBorder) {
                        boton.setBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 2, true));
                    }
                }
            }
            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(Color.WHITE);
                if (boton.getBorder() instanceof LineBorder) {
                    boton.setBorder(new LineBorder(ConfiguracionSistema.COLOR_10, 2, true));
                }
            }
        });
    }

    public void mostrarProductos(List<Producto> productos, int indiceInicial) {
        modeloTabla.setRowCount(0);
        modeloTabla.setColumnIdentifiers(new Object[]{"Código", "Nombre", "Cantidad", "Precio", "Modificar Datos"});
        for (Producto producto : productos) {
            modeloTabla.addRow(new Object[]{
                producto.obtenerIdArticulo(),
                producto.obtenerNombreArticulo(),
                producto.obtenerCantidadProducto(),
                String.format("$%.2f", producto.obtenerPrecioArticulo()),
                "Modificar"
            });
        }
        configurarColumnaModificar(4, indiceInicial);
        ajustarAnchosColumnas(true);
        estaEnServicio = false;
    }

    public void mostrarServicios(List<Servicio> servicios, int indiceInicial) {
        modeloTabla.setRowCount(0);
        modeloTabla.setColumnIdentifiers(new Object[]{"Nombre", "Precio", "Modificar Datos"});
        for (Servicio servicio : servicios) {
            modeloTabla.addRow(new Object[]{
                servicio.obtenerNombreArticulo(),
                String.format("$%.2f", servicio.obtenerPrecioArticulo()),
                "Modificar"
            });
        }
        configurarColumnaModificar(2, indiceInicial);
        ajustarAnchosColumnas(false);
        estaEnServicio = true;
    }

    public void configurarColumnaModificar(int columna, int indiceInicial) {
        TableColumn columnaModificar = tabla.getColumnModel().getColumn(columna);
        columnaModificar.setCellRenderer(new BotonModificarRenderer());
        columnaModificar.setCellEditor(new BotonModificarEditor(indiceInicial));
    }

    public void ajustarAnchosColumnas(boolean esProducto) {
        TableColumnModel columnas = tabla.getColumnModel();
        if (esProducto) {
            columnas.getColumn(0).setPreferredWidth(120);
            columnas.getColumn(1).setPreferredWidth(190);
            columnas.getColumn(2).setPreferredWidth(150);
            columnas.getColumn(3).setPreferredWidth(150);
            columnas.getColumn(4).setPreferredWidth(190);
        } else {
            columnas.getColumn(0).setPreferredWidth(350);
            columnas.getColumn(1).setPreferredWidth(200);
            columnas.getColumn(2).setPreferredWidth(220);
        }
    }

    public void actualizarPaginacion(boolean mostrarAnterior, boolean mostrarSiguiente, int paginaActual, int totalPaginas) {
        botonAnterior.setVisible(mostrarAnterior);
        botonSiguiente.setVisible(mostrarSiguiente);
        if (totalPaginas > 0) {
            etiquetaPagina.setText("Página " + (paginaActual + 1) + " de " + totalPaginas);
        } else {
            etiquetaPagina.setText("No hay registros disponibles");
        }
        revalidate();
        repaint();
    }

    public void actualizarSeccion(boolean mostrarProductos) {
        botonProductos.setBackground(mostrarProductos ? ConfiguracionSistema.COLOR_3 : Color.WHITE);
        botonServicios.setBackground(mostrarProductos ? Color.WHITE : ConfiguracionSistema.COLOR_3);
    }

    public JButton obtenerBotonProductos() {
        return botonProductos;
    }

    public JButton obtenerBotonServicios() {
        return botonServicios;
    }

    public JButton obtenerBotonRegistrar() {
        return botonRegistrar;
    }

    public JButton obtenerBotonMenuPrincipal() {
        return botonMenuPrincipal;
    }

    public JButton obtenerBotonAnterior() {
        return botonAnterior;
    }

    public JButton obtenerBotonSiguiente() {
        return botonSiguiente;
    }

    public void establecerAccionModificar(IntConsumer accionModificar) {
        this.accionModificar = accionModificar;
    }

    public class BotonModificarRenderer extends JButton implements TableCellRenderer {
        public BotonModificarRenderer() {
            setText("Modificar");
            setFont(new Font("SansSerif", Font.PLAIN, 15));
            setForeground(ConfiguracionSistema.COLOR_10);
            setBackground(Color.WHITE);
            setFocusPainted(false);
            setBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 1, true));
        }
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean seleccionado, boolean tieneFoco, int fila, int columna) {
            setText(value == null ? "Modificar" : value.toString());
            setBackground(seleccionado ? ConfiguracionSistema.COLOR_2 : Color.WHITE);
            return this;
        }
    }

    public class BotonModificarEditor extends AbstractCellEditor implements TableCellEditor {
        private final JButton boton;
        private int indiceRegistro;
        public BotonModificarEditor(int indiceInicial) {
            boton = new JButton("Modificar");
            boton.setFont(new Font("SansSerif", Font.PLAIN, 15));
            boton.setForeground(ConfiguracionSistema.COLOR_10);
            boton.setBackground(Color.WHITE);
            boton.setFocusPainted(false);
            boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            boton.setBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 1, true));
            boton.addActionListener(e -> {
                fireEditingStopped();
                if (accionModificar != null) {
                    accionModificar.accept(indiceRegistro);
                }
            });
        }
        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean seleccionado, int fila, int columna) {
            indiceRegistro = fila;
            return boton;
        }
        @Override
        public Object getCellEditorValue() {
            return "Modificar";
        }
    }

    public void establecerIndiceInicialModificar(int indiceInicial) {
        int columna = modeloTabla.getColumnCount() - 1;
        tabla.getColumnModel().getColumn(columna).setCellEditor(new BotonModificarEditorConIndice(indiceInicial));
    }

    public class BotonModificarEditorConIndice extends AbstractCellEditor implements TableCellEditor {
        private final JButton boton = new JButton("Modificar");
        private final int indiceInicial;
        private int indiceRegistro;
        public BotonModificarEditorConIndice(int indiceInicial) {
            this.indiceInicial = indiceInicial;
            boton.setFont(new Font("SansSerif", Font.PLAIN, 15));
            boton.setForeground(ConfiguracionSistema.COLOR_10);
            boton.setBackground(Color.WHITE);
            boton.setFocusPainted(false);
            boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            boton.setBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 1, true));
            boton.addActionListener(e -> {
                fireEditingStopped();
                if (accionModificar != null) {
                    accionModificar.accept(indiceInicial + indiceRegistro);
                }
            });
        }
        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean seleccionado, int fila, int columna) {
            indiceRegistro = fila;
            return boton;
        }
        @Override
        public Object getCellEditorValue() {
            return "Modificar";
        }
    }
}