package codigoFuente.vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableCellEditor;
import java.awt.*;
import java.awt.event.*;
import java.util.function.IntConsumer;

import codigoFuente.utilidades.ConfiguracionSistema;


public class VentanaNuevaVenta extends JFrame {
    private JButton botonAgregarProducto;
    private JButton botonAgregarDescuento;
    private JButton botonProcesarPago;
    private JButton botonMenuPrincipal;
    private JTable tablaDetalles;
    private JTable tablaDescuentos;
    private DefaultTableModel modeloDetalles;
    private DefaultTableModel modeloDescuentos;
    private JLabel etiquetaSubtotal;
    private JLabel etiquetaDescuento;
    private JLabel etiquetaTotal;
    private IntConsumer accionEliminarDetalle;
    private IntConsumer accionEliminarDescuento;
    private Runnable accionAgregarProducto;
    private final Color BLANCO = Color.WHITE;

    public VentanaNuevaVenta() {
        configurarVentana();
        inicializarComponentes();
        configurarEventos();
    }

    public void configurarVentana() {
        setTitle("Registrar Venta - " + ConfiguracionSistema.NOMBRE_SISTEMA);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setMinimumSize(new Dimension(950, 700));
        setSize(1150, 800);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    public void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 20));
        panelPrincipal.setBackground(ConfiguracionSistema.COLOR_FONDO);
        panelPrincipal.setBorder(new EmptyBorder(20, 30, 25, 30));
        setContentPane(panelPrincipal);
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(ConfiguracionSistema.COLOR_PRINCIPAL);
        encabezado.setBorder(new EmptyBorder(12, 15, 12, 15));
        JLabel titulo = new JLabel("Registrar Venta");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 25));
        titulo.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);
        JLabel nombreSistema = new JLabel(ConfiguracionSistema.NOMBRE_SISTEMA);
        nombreSistema.setFont(new Font("SansSerif", Font.PLAIN, 19));
        nombreSistema.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);
        encabezado.add(titulo, BorderLayout.WEST);
        encabezado.add(nombreSistema, BorderLayout.EAST);
        encabezado.setBorder(BorderFactory.createCompoundBorder(new LineBorder(ConfiguracionSistema.COLOR_10, 1), new EmptyBorder(12, 15, 12, 15)));
        panelPrincipal.add(encabezado, BorderLayout.NORTH);
        JPanel contenedor = new JPanel(new BorderLayout(15, 20));
        contenedor.setBackground(BLANCO);
        contenedor.setBorder(BorderFactory.createCompoundBorder(new BordeRedondeado(ConfiguracionSistema.COLOR_9, 2, 25), new EmptyBorder(20, 25, 20, 25)));
        JPanel panelBotones = new JPanel(new GridLayout(1, 4, 15, 0));
        panelBotones.setBackground(BLANCO);
        botonAgregarProducto = crearBoton("Añadir producto");
        botonAgregarDescuento = crearBoton("Añadir descuento");
        botonProcesarPago = crearBoton("Procesar pago");
        botonMenuPrincipal = crearBoton("Menú principal");
        panelBotones.add(botonAgregarProducto);
        panelBotones.add(botonAgregarDescuento);
        panelBotones.add(botonProcesarPago);
        panelBotones.add(botonMenuPrincipal);
        JPanel panelTablas = new JPanel();
        panelTablas.setLayout(new BoxLayout(panelTablas, BoxLayout.Y_AXIS));
        panelTablas.setBackground(BLANCO);
        JLabel tituloDetalles = crearTituloSeccion("Artículos de la venta");
        panelTablas.add(tituloDetalles);
        panelTablas.add(Box.createVerticalStrut(8));
        modeloDetalles = crearModeloTabla(new String[]{"Código", "Nombre", "Cantidad", "Precio", "Eliminar"});
        tablaDetalles = crearTabla(modeloDetalles);
        JScrollPane scrollDetalles = new JScrollPane(tablaDetalles);
        scrollDetalles.setPreferredSize(new Dimension(900, 250));
        scrollDetalles.setMinimumSize(new Dimension(400, 180));
        scrollDetalles.setBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 1));
        panelTablas.add(scrollDetalles);
        panelTablas.add(Box.createVerticalStrut(20));
        JLabel tituloDescuentos = crearTituloSeccion("Descuentos aplicados");
        panelTablas.add(tituloDescuentos);
        panelTablas.add(Box.createVerticalStrut(8));
        modeloDescuentos = crearModeloTabla(new String[]{"Identificador", "Nombre", "Porcentaje", "Tipo", "Eliminar"});
        tablaDescuentos = crearTabla(modeloDescuentos);
        JScrollPane scrollDescuentos = new JScrollPane(tablaDescuentos);
        scrollDescuentos.setPreferredSize(new Dimension(900, 190));
        scrollDescuentos.setMinimumSize(new Dimension(400, 150));
        scrollDescuentos.setBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 1));
        panelTablas.add(scrollDescuentos);
        JPanel panelImportes = new JPanel(new GridLayout(3, 2, 10, 8));
        panelImportes.setBackground(BLANCO);
        panelImportes.setBorder(new EmptyBorder(15, 5, 5, 5));
        etiquetaSubtotal = crearEtiquetaImporte();
        etiquetaDescuento = crearEtiquetaImporte();
        etiquetaTotal = crearEtiquetaImporte();
        panelImportes.add(crearEtiquetaTexto("Subtotal:"));
        panelImportes.add(etiquetaSubtotal);
        panelImportes.add(crearEtiquetaTexto("Descuento total:"));
        panelImportes.add(etiquetaDescuento);
        panelImportes.add(crearEtiquetaTexto("Total a pagar:"));
        panelImportes.add(etiquetaTotal);
        JPanel panelContenido = new JPanel(new BorderLayout(0, 10));
        panelContenido.setBackground(BLANCO);
        panelContenido.add(panelTablas, BorderLayout.CENTER);
        panelContenido.add(panelImportes, BorderLayout.SOUTH);
        contenedor.add(panelBotones, BorderLayout.NORTH);
        contenedor.add(panelContenido, BorderLayout.CENTER);
        panelPrincipal.add(contenedor, BorderLayout.CENTER);
        configurarBotonesTabla();
        actualizarImportes(0, 0, 0);
    }

    public void configurarEventos() {
        botonAgregarProducto.addActionListener(e -> {
            if (accionAgregarProducto != null) {
                accionAgregarProducto.run();
            }
        });
    }

    public JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.BOLD, 16));
        boton.setForeground(ConfiguracionSistema.COLOR_10);
        boton.setBackground(BLANCO);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createCompoundBorder(new BordeRedondeado(ConfiguracionSistema.COLOR_10, 2, 18), new EmptyBorder(12, 8, 12, 8)));
        boton.setPreferredSize(new Dimension(200, 50));
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(ConfiguracionSistema.COLOR_3);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(BLANCO);
            }
        });
        return boton;
    }

    public JLabel crearTituloSeccion(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 19));
        etiqueta.setForeground(ConfiguracionSistema.COLOR_PRINCIPAL);
        return etiqueta;
    }

    public JLabel crearEtiquetaTexto(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 16));
        etiqueta.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        return etiqueta;
    }

    public JLabel crearEtiquetaImporte() {
        JLabel etiqueta = new JLabel("$0.00");
        etiqueta.setFont(new Font("SansSerif", Font.PLAIN, 16));
        etiqueta.setForeground(ConfiguracionSistema.COLOR_10);
        return etiqueta;
    }

    public DefaultTableModel crearModeloTabla(String[] columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return columna == getColumnCount() - 1;
            }
        };
    }

    public JTable crearTabla(DefaultTableModel modelo) {
        JTable tabla = new JTable(modelo);
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 15));
        tabla.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        tabla.setBackground(BLANCO);
        tabla.setRowHeight(42);
        tabla.setGridColor(ConfiguracionSistema.COLOR_5);
        tabla.setShowGrid(true);
        tabla.setSelectionBackground(ConfiguracionSistema.COLOR_2);
        tabla.setSelectionForeground(ConfiguracionSistema.COLOR_11);
        tabla.setFillsViewportHeight(true);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tabla.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 15));
        tabla.getTableHeader().setForeground(ConfiguracionSistema.COLOR_11);
        tabla.getTableHeader().setBackground(ConfiguracionSistema.COLOR_3);
        tabla.getTableHeader().setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, ConfiguracionSistema.COLOR_9));
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.getTableHeader().setResizingAllowed(false);
        return tabla;
    }

    public void configurarBotonesTabla() {
        configurarColumnaEliminar(tablaDetalles, 4, true);
        configurarColumnaEliminar(tablaDescuentos, 4, false);
    }

    public void configurarColumnaEliminar(JTable tabla, int columna, boolean esDetalle) {
        tabla.getColumnModel().getColumn(columna).setCellRenderer(new RenderizadorBoton());
        tabla.getColumnModel().getColumn(columna).setCellEditor(new EditorBoton(esDetalle));
        tabla.getColumnModel().getColumn(columna).setPreferredWidth(110);
    }

    public void mostrarDetalles(Object[][] datos) {
        modeloDetalles.setRowCount(0);
        for (Object[] fila : datos) {
            modeloDetalles.addRow(fila);
        }
    }

    public void mostrarDescuentos(Object[][] datos) {
        modeloDescuentos.setRowCount(0);
        for (Object[] fila : datos) {
            modeloDescuentos.addRow(fila);
        }
    }

    public void actualizarImportes(double subtotal, double descuento, double total) {
        etiquetaSubtotal.setText(String.format("$%.2f", subtotal));
        etiquetaDescuento.setText(String.format("$%.2f", descuento));
        etiquetaTotal.setText(String.format("$%.2f", total));
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public void establecerAccionAgregarProducto(Runnable accion) {
        accionAgregarProducto = accion;
    }

    public void establecerAccionEliminarDetalle(IntConsumer accion) {
        accionEliminarDetalle = accion;
    }

    public void establecerAccionEliminarDescuento(IntConsumer accion) {
        accionEliminarDescuento = accion;
    }

    public JButton obtenerBotonAgregarProducto() {
        return botonAgregarProducto;
    }

    public JButton obtenerBotonAgregarDescuento() {
        return botonAgregarDescuento;
    }

    public JButton obtenerBotonProcesarPago() {
        return botonProcesarPago;
    }

    public JButton obtenerBotonMenuPrincipal() {
        return botonMenuPrincipal;
    }

    public class RenderizadorBoton extends JButton implements TableCellRenderer {
        public RenderizadorBoton() {
            setText("Eliminar");
            setOpaque(true);
            setForeground(ConfiguracionSistema.COLOR_10);
            setBackground(BLANCO);
            setFont(new Font("SansSerif", Font.PLAIN, 14));
            setBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 1));
            setFocusPainted(false);
        }
        @Override
        public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionado, boolean tieneFoco, int fila, int columna) {
            return this;
        }
    }

    public class EditorBoton extends AbstractCellEditor implements TableCellEditor {
        private final JButton boton;
        private final boolean esDetalle;
        private int filaSeleccionada;
        public EditorBoton(boolean esDetalle) {
            this.esDetalle = esDetalle;
            boton = new JButton("Eliminar");
            boton.setForeground(ConfiguracionSistema.COLOR_10);
            boton.setBackground(BLANCO);
            boton.setFont(new Font("SansSerif", Font.PLAIN, 14));
            boton.setBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 1));
            boton.setFocusPainted(false);
            boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            boton.addActionListener(e -> {
                int filaModelo = esDetalle ? tablaDetalles.convertRowIndexToModel(filaSeleccionada) : tablaDescuentos.convertRowIndexToModel(filaSeleccionada);
                fireEditingStopped();
                if (esDetalle && accionEliminarDetalle != null) {
                    accionEliminarDetalle.accept(filaModelo);
                } else if (!esDetalle && accionEliminarDescuento != null) {
                    accionEliminarDescuento.accept(filaModelo);
                }
            });
        }
        @Override
        public Component getTableCellEditorComponent(JTable tabla, Object valor, boolean seleccionado, int fila, int columna) {
            filaSeleccionada = fila;
            return boton;
        }
        @Override
        public Object getCellEditorValue() {
            return "Eliminar";
        }
    }

    public static class BordeRedondeado extends javax.swing.border.AbstractBorder {
        private final Color color;
        private final int grosor;
        private final int radio;
        public BordeRedondeado(Color color, int grosor, int radio) {
            this.color = color;
            this.grosor = grosor;
            this.radio = radio;
        }
        @Override
        public void paintBorder(Component componente, Graphics grafico, int x, int y, int ancho, int alto) {
            Graphics2D g2 = (Graphics2D) grafico.create();
            g2.setColor(color);
            g2.setStroke(new BasicStroke(grosor));
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.drawRoundRect(x + grosor / 2, y + grosor / 2, ancho - grosor, alto - grosor, radio, radio);
            g2.dispose();
        }
        @Override
        public Insets getBorderInsets(Component componente) {
            return new Insets(8, 8, 8, 8);
        }
        @Override
        public Insets getBorderInsets(Component componente, Insets insets) {
            insets.set(8, 8, 8, 8);
            return insets;
        }
    }
}