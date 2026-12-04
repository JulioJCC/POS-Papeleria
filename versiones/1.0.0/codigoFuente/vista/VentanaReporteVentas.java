package codigoFuente.vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableCellEditor;
import java.awt.*;
import java.awt.event.*;
import java.util.function.IntConsumer;

import codigoFuente.utilidades.ConfiguracionSistema;

public class VentanaReporteVentas extends JFrame {
    private JLabel etiquetaCantidadVentas;
    private JLabel etiquetaDineroRecaudado;
    private JTable tablaReportes;
    private DefaultTableModel modeloReportes;
    private JButton botonMenuPrincipal;
    private IntConsumer accionVerReporte;

    private final Color BLANCO = Color.WHITE;

    public VentanaReporteVentas() {
        configurarVentana();
        inicializarComponentes();
    }

    public void configurarVentana() {
        setTitle("Reporte de Ventas - " + ConfiguracionSistema.NOMBRE_SISTEMA);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setMinimumSize(new Dimension(900, 650));
        setSize(1150, 750);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
    }

    public void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 20));
        panelPrincipal.setBackground(ConfiguracionSistema.COLOR_FONDO);
        panelPrincipal.setBorder(new EmptyBorder(20, 35, 25, 35));
        setContentPane(panelPrincipal);
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(ConfiguracionSistema.COLOR_PRINCIPAL);
        encabezado.setBorder(new EmptyBorder(15, 20, 15, 20));
        JLabel titulo = new JLabel("Reporte de Ventas");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        titulo.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);
        JLabel nombreSistema = new JLabel(ConfiguracionSistema.NOMBRE_SISTEMA);
        nombreSistema.setFont(new Font("SansSerif", Font.BOLD, 21));
        nombreSistema.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);
        encabezado.add(titulo, BorderLayout.WEST);
        encabezado.add(nombreSistema, BorderLayout.EAST);
        panelPrincipal.add(encabezado, BorderLayout.NORTH);
        JPanel contenedor = new JPanel(new BorderLayout(15, 20));
        contenedor.setBackground(BLANCO);
        contenedor.setBorder(BorderFactory.createCompoundBorder(new BordeRedondeado(ConfiguracionSistema.COLOR_9, 2, 20), new EmptyBorder(20, 25, 20, 25)));
        JLabel tituloEstadisticas = new JLabel("Estadísticas del negocio", SwingConstants.CENTER);
        tituloEstadisticas.setFont(new Font("SansSerif", Font.BOLD, 21));
        tituloEstadisticas.setForeground(ConfiguracionSistema.COLOR_9);
        tituloEstadisticas.setBorder(new EmptyBorder(0, 0, 12, 0));
        JPanel panelEstadisticas = new JPanel(new FlowLayout(FlowLayout.LEFT, 70, 20));
        panelEstadisticas.setBackground(BLANCO);
        JPanel tarjetaVentas = crearTarjetaEstadistica("Ventas realizadas");
        etiquetaCantidadVentas = crearValorEstadistica("0");
        tarjetaVentas.add(etiquetaCantidadVentas);
        JPanel tarjetaDinero = crearTarjetaEstadistica("Dinero recaudado");
        etiquetaDineroRecaudado = crearValorEstadistica("$0.00");
        tarjetaDinero.add(etiquetaDineroRecaudado);
        panelEstadisticas.add(tarjetaVentas);
        panelEstadisticas.add(tarjetaDinero);
        botonMenuPrincipal = crearBoton("Menú principal");
        JPanel panelMenu = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 25));
        panelMenu.setBackground(BLANCO);
        botonMenuPrincipal.setPreferredSize(new Dimension(220, 50));
        panelMenu.add(botonMenuPrincipal);
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(BLANCO);
        panelSuperior.add(panelEstadisticas, BorderLayout.CENTER);
        panelSuperior.add(panelMenu, BorderLayout.EAST);
        JPanel panelTabla = new JPanel(new BorderLayout(0, 10));
        panelTabla.setBackground(BLANCO);
        JLabel tituloTabla = new JLabel("Historial de reportes");
        tituloTabla.setFont(new Font("SansSerif", Font.BOLD, 18));
        tituloTabla.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        modeloReportes = new DefaultTableModel(new String[]{"Identificador", "Día de reporte", "Ver reporte"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return columna == 2;
            }
        };
        tablaReportes = new JTable(modeloReportes);
        configurarTabla();
        JScrollPane scroll = new JScrollPane(tablaReportes);
        scroll.setBorder(BorderFactory.createLineBorder(ConfiguracionSistema.COLOR_9, 2));
        scroll.setPreferredSize(new Dimension(900, 300));
        panelTabla.add(tituloTabla, BorderLayout.NORTH);
        panelTabla.add(scroll, BorderLayout.CENTER);
        JPanel panelContenido = new JPanel(new BorderLayout(0, 20));
        panelContenido.setBackground(BLANCO);
        panelContenido.add(panelSuperior, BorderLayout.NORTH);
        panelContenido.add(panelTabla, BorderLayout.CENTER);
        contenedor.add(tituloEstadisticas, BorderLayout.NORTH);
        contenedor.add(panelContenido, BorderLayout.CENTER);
        panelPrincipal.add(contenedor, BorderLayout.CENTER);
    }

    public JPanel crearTarjetaEstadistica(String titulo) {
        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));
        tarjeta.setBackground(BLANCO);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(new BordeRedondeado(ConfiguracionSistema.COLOR_9, 2, 25), new EmptyBorder(15, 25, 15, 25)));
        tarjeta.setPreferredSize(new Dimension(220, 125));
        JLabel etiqueta = new JLabel(titulo);
        etiqueta.setFont(new Font("SansSerif", Font.PLAIN, 16));
        etiqueta.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        etiqueta.setAlignmentX(Component.CENTER_ALIGNMENT);
        tarjeta.add(etiqueta);
        tarjeta.add(Box.createVerticalStrut(15));
        return tarjeta;
    }

    public JLabel crearValorEstadistica(String valor) {
        JLabel etiqueta = new JLabel(valor);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 22));
        etiqueta.setForeground(ConfiguracionSistema.COLOR_9);
        etiqueta.setAlignmentX(Component.CENTER_ALIGNMENT);
        return etiqueta;
    }

    public void configurarTabla() {
        tablaReportes.setFont(new Font("SansSerif", Font.PLAIN, 15));
        tablaReportes.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        tablaReportes.setBackground(BLANCO);
        tablaReportes.setRowHeight(45);
        tablaReportes.setGridColor(ConfiguracionSistema.COLOR_5);
        tablaReportes.setShowGrid(true);
        tablaReportes.setSelectionBackground(ConfiguracionSistema.COLOR_2);
        tablaReportes.setSelectionForeground(ConfiguracionSistema.COLOR_11);
        tablaReportes.setFillsViewportHeight(true);
        tablaReportes.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tablaReportes.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 15));
        tablaReportes.getTableHeader().setForeground(ConfiguracionSistema.COLOR_11);
        tablaReportes.getTableHeader().setBackground(ConfiguracionSistema.COLOR_3);
        tablaReportes.getTableHeader().setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, ConfiguracionSistema.COLOR_9));
        tablaReportes.getTableHeader().setReorderingAllowed(false);
        tablaReportes.getTableHeader().setResizingAllowed(false);
        tablaReportes.getColumnModel().getColumn(2).setCellRenderer(new RenderizadorBoton());
        tablaReportes.getColumnModel().getColumn(2).setCellEditor(new EditorBoton());
    }

    public JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.PLAIN, 16));
        boton.setForeground(ConfiguracionSistema.COLOR_10);
        boton.setBackground(BLANCO);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createCompoundBorder(new BordeRedondeado(ConfiguracionSistema.COLOR_10, 2, 15), new EmptyBorder(10, 15, 10, 15)));
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(ConfiguracionSistema.COLOR_3);
                boton.setBorder(BorderFactory.createCompoundBorder(new BordeRedondeado(ConfiguracionSistema.COLOR_9, 2, 15), new EmptyBorder(10, 15, 10, 15)));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(BLANCO);
                boton.setBorder(BorderFactory.createCompoundBorder(new BordeRedondeado(ConfiguracionSistema.COLOR_10, 2, 15), new EmptyBorder(10, 15, 10, 15)));
            }
        });
        return boton;
    }

    public void mostrarReportes(Object[][] datos) {
        modeloReportes.setRowCount(0);
        for (Object[] fila : datos) {
            modeloReportes.addRow(fila);
        }
    }

    public void actualizarEstadisticas(int cantidadVentas, double dineroRecaudado) {
        etiquetaCantidadVentas.setText(String.valueOf(cantidadVentas));
        etiquetaDineroRecaudado.setText(String.format("$%.2f", dineroRecaudado));
    }

    public void establecerAccionVerReporte(IntConsumer accion) {
        accionVerReporte = accion;
    }

    public JButton obtenerBotonMenuPrincipal() {
        return botonMenuPrincipal;
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    public class RenderizadorBoton extends JButton implements TableCellRenderer {
        public RenderizadorBoton() {
            setText("Ver reporte");
            setOpaque(true);
            setForeground(ConfiguracionSistema.COLOR_10);
            setBackground(BLANCO);
            setFont(new Font("SansSerif", Font.PLAIN, 14));
            setFocusPainted(false);
            setBorder(BorderFactory.createLineBorder(ConfiguracionSistema.COLOR_9));
        }
        @Override
        public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionado, boolean tieneFoco, int fila, int columna) {
            return this;
        }
    }

    public class EditorBoton extends AbstractCellEditor implements TableCellEditor {
        private final JButton boton = new JButton("Ver reporte");
        private int filaSeleccionada;
        public EditorBoton() {
            boton.setForeground(ConfiguracionSistema.COLOR_10);
            boton.setBackground(BLANCO);
            boton.setFont(new Font("SansSerif", Font.PLAIN, 14));
            boton.setFocusPainted(false);
            boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            boton.setBorder(BorderFactory.createLineBorder(ConfiguracionSistema.COLOR_9));
            boton.addActionListener(e -> {
                int filaModelo = tablaReportes.convertRowIndexToModel(filaSeleccionada);
                fireEditingStopped();
                if (accionVerReporte != null) {
                    accionVerReporte.accept(filaModelo);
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
            return "Ver reporte";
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