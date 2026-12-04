package codigoFuente.vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableCellEditor;
import java.awt.*;
import java.awt.event.*;
import java.util.function.IntConsumer;

import codigoFuente.modelo.Reporte;
import codigoFuente.utilidades.ConfiguracionSistema;

public class VentanaReporteIndividual extends JFrame {
    private JLabel etiquetaIdentificador;
    private JLabel etiquetaFecha;
    private JLabel etiquetaCantidadVentas;
    private JLabel etiquetaTotal;
    private JLabel etiquetaPromedio;
    private JTable tablaTickets;
    private DefaultTableModel modeloTickets;
    private JButton botonRegresar;
    private IntConsumer accionVerTicket;

    private final Color BLANCO = Color.WHITE;

    public VentanaReporteIndividual(Reporte reporte) {
        configurarVentana();
        inicializarComponentes(reporte);
    }

    public void configurarVentana() {
        setTitle("Detalle del reporte - " + ConfiguracionSistema.NOMBRE_SISTEMA);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(850, 600));
        setSize(1050, 700);
        setLocationRelativeTo(null);
    }

    public void inicializarComponentes(Reporte reporte) {
        JPanel principal = new JPanel(new BorderLayout(0, 20));
        principal.setBackground(ConfiguracionSistema.COLOR_FONDO);
        principal.setBorder(new EmptyBorder(20, 30, 25, 30));
        setContentPane(principal);
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(ConfiguracionSistema.COLOR_PRINCIPAL);
        encabezado.setBorder(new EmptyBorder(15, 20, 15, 20));
        JLabel titulo = new JLabel("Detalle del reporte");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        titulo.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);
        JLabel nombreSistema = new JLabel(ConfiguracionSistema.NOMBRE_SISTEMA);
        nombreSistema.setFont(new Font("SansSerif", Font.BOLD, 19));
        nombreSistema.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);
        encabezado.add(titulo, BorderLayout.WEST);
        encabezado.add(nombreSistema, BorderLayout.EAST);
        principal.add(encabezado, BorderLayout.NORTH);
        JPanel contenedor = new JPanel(new BorderLayout(15, 20));
        contenedor.setBackground(BLANCO);
        contenedor.setBorder(BorderFactory.createCompoundBorder(new BordeRedondeado(ConfiguracionSistema.COLOR_9, 2, 20), new EmptyBorder(20, 25, 20, 25)));
        JPanel informacion = new JPanel(new GridLayout(2, 3, 20, 15));
        informacion.setBackground(BLANCO);
        etiquetaIdentificador = crearEtiqueta("Identificador: " + reporte.obtenerIdReporte());
        etiquetaFecha = crearEtiqueta("Fecha: " + reporte.obtenerFechaReporte());
        etiquetaCantidadVentas = crearEtiqueta("Ventas: " + reporte.calcularCantidadVentas());
        etiquetaTotal = crearEtiqueta("Total recaudado: " + String.format("$%.2f", reporte.calcularTotalVentas()));
        etiquetaPromedio = crearEtiqueta("Promedio por venta: " + String.format("$%.2f", reporte.calcularPromedioVenta()));
        informacion.add(etiquetaIdentificador);
        informacion.add(etiquetaFecha);
        informacion.add(etiquetaCantidadVentas);
        informacion.add(etiquetaTotal);
        informacion.add(etiquetaPromedio);
        JLabel tituloTabla = crearEtiqueta("Tickets del día");
        tituloTabla.setFont(new Font("SansSerif", Font.BOLD, 19));
        modeloTickets = new DefaultTableModel(new String[]{"Identificador", "Hora", "Importe", "Método de pago", "Ver ticket"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return columna == 4;
            }
        };
        tablaTickets = new JTable(modeloTickets);
        configurarTabla();
        JScrollPane scroll = new JScrollPane(tablaTickets);
        scroll.setBorder(BorderFactory.createLineBorder(ConfiguracionSistema.COLOR_9, 2));
        JPanel panelTabla = new JPanel(new BorderLayout(0, 10));
        panelTabla.setBackground(BLANCO);
        panelTabla.add(tituloTabla, BorderLayout.NORTH);
        panelTabla.add(scroll, BorderLayout.CENTER);
        botonRegresar = crearBoton("Cerrar");
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelInferior.setBackground(BLANCO);
        panelInferior.add(botonRegresar);
        contenedor.add(informacion, BorderLayout.NORTH);
        contenedor.add(panelTabla, BorderLayout.CENTER);
        contenedor.add(panelInferior, BorderLayout.SOUTH);
        principal.add(contenedor, BorderLayout.CENTER);
    }

    public JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("SansSerif", Font.PLAIN, 16));
        etiqueta.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        return etiqueta;
    }

    public JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.PLAIN, 15));
        boton.setForeground(ConfiguracionSistema.COLOR_10);
        boton.setBackground(BLANCO);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createCompoundBorder(new BordeRedondeado(ConfiguracionSistema.COLOR_10, 2, 15), new EmptyBorder(10, 20, 10, 20)));
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(ConfiguracionSistema.COLOR_3);
                boton.setBorder(BorderFactory.createCompoundBorder(new BordeRedondeado(ConfiguracionSistema.COLOR_9, 2, 15), new EmptyBorder(10, 20, 10, 20)));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(BLANCO);
                boton.setBorder(BorderFactory.createCompoundBorder(new BordeRedondeado(ConfiguracionSistema.COLOR_10, 2, 15), new EmptyBorder(10, 20, 10, 20)));
            }
        });
        return boton;
    }

    public void configurarTabla() {
        tablaTickets.setFont(new Font("SansSerif", Font.PLAIN, 14));
        tablaTickets.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        tablaTickets.setBackground(BLANCO);
        tablaTickets.setSelectionBackground(ConfiguracionSistema.COLOR_2);
        tablaTickets.setSelectionForeground(ConfiguracionSistema.COLOR_11);
        tablaTickets.setRowHeight(42);
        tablaTickets.setGridColor(ConfiguracionSistema.COLOR_5);
        tablaTickets.setShowGrid(true);
        tablaTickets.setFillsViewportHeight(true);
        tablaTickets.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tablaTickets.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        tablaTickets.getTableHeader().setForeground(ConfiguracionSistema.COLOR_11);
        tablaTickets.getTableHeader().setBackground(ConfiguracionSistema.COLOR_3);
        tablaTickets.getTableHeader().setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, ConfiguracionSistema.COLOR_9));
        tablaTickets.getTableHeader().setReorderingAllowed(false);
        tablaTickets.getTableHeader().setResizingAllowed(false);
        tablaTickets.getColumnModel().getColumn(4).setCellRenderer(new RenderizadorBoton());
        tablaTickets.getColumnModel().getColumn(4).setCellEditor(new EditorBoton());
    }

    public void mostrarTickets(Object[][] datos) {
        modeloTickets.setRowCount(0);
        for (Object[] fila : datos) {
            modeloTickets.addRow(fila);
        }
    }

    public void establecerAccionVerTicket(IntConsumer accion) {
        accionVerTicket = accion;
    }

    public JButton obtenerBotonRegresar() {
        return botonRegresar;
    }

    public void mostrarDetalleTicket(String detalle) {
        JTextArea area = new JTextArea(detalle, 20, 55);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));
        area.setEditable(false);
        area.setCaretPosition(0);
        area.setBackground(BLANCO);
        area.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        area.setBorder(new EmptyBorder(10, 10, 10, 10));
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(650, 420));
        scroll.setBorder(BorderFactory.createLineBorder(ConfiguracionSistema.COLOR_9, 2));
        JOptionPane.showMessageDialog(this, scroll, "Detalle del ticket", JOptionPane.INFORMATION_MESSAGE);
    }

    public class RenderizadorBoton extends JButton implements TableCellRenderer {
        public RenderizadorBoton() {
            setText("Ver ticket");
            setOpaque(true);
            setForeground(ConfiguracionSistema.COLOR_10);
            setBackground(BLANCO);
            setFont(new Font("SansSerif", Font.PLAIN, 13));
            setFocusPainted(false);
            setBorder(BorderFactory.createLineBorder(ConfiguracionSistema.COLOR_9));
        }
        @Override
        public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionado, boolean tieneFoco, int fila, int columna) {
            return this;
        }
    }

    public class EditorBoton extends AbstractCellEditor implements TableCellEditor {
        private final JButton boton = new JButton("Ver ticket");
        private int filaSeleccionada;
        public EditorBoton() {
            boton.setForeground(ConfiguracionSistema.COLOR_10);
            boton.setBackground(BLANCO);
            boton.setFont(new Font("SansSerif", Font.PLAIN, 13));
            boton.setFocusPainted(false);
            boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            boton.setBorder(BorderFactory.createLineBorder(ConfiguracionSistema.COLOR_9));
            boton.addActionListener(e -> {
                int filaModelo = tablaTickets.convertRowIndexToModel(filaSeleccionada);
                fireEditingStopped();
                if (accionVerTicket != null) {
                    accionVerTicket.accept(filaModelo);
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
            return "Ver ticket";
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