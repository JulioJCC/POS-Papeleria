
package codigoFuente.vista;

import codigoFuente.modelo.Reporte;
import codigoFuente.utilidades.ConfiguracionSistema;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableCellEditor;
import java.awt.*;
import java.awt.event.*;
import java.util.function.IntConsumer;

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

    private final Color NEGRO = Color.BLACK;
    private final Color BLANCO = Color.WHITE;

    public VentanaReporteIndividual(Reporte reporte) {
        configurarVentana();
        inicializarComponentes(reporte);
    }

    private void configurarVentana() {
        setTitle("Detalle del reporte - " + ConfiguracionSistema.NOMBRE_SISTEMA);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(850, 600));
        setSize(1050, 700);
        setLocationRelativeTo(null);
    }

    private void inicializarComponentes(Reporte reporte) {
        JPanel principal = new JPanel(new BorderLayout(0, 20));
        principal.setBackground(BLANCO);
        principal.setBorder(new EmptyBorder(20, 30, 25, 30));
        setContentPane(principal);

        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(BLANCO);
        encabezado.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, NEGRO),
            new EmptyBorder(0, 5, 15, 5)
        ));

        JLabel titulo = new JLabel("Detalle del reporte");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        titulo.setForeground(NEGRO);

        JLabel nombreSistema = new JLabel(ConfiguracionSistema.NOMBRE_SISTEMA);
        nombreSistema.setFont(new Font("SansSerif", Font.BOLD, 19));
        nombreSistema.setForeground(NEGRO);

        encabezado.add(titulo, BorderLayout.WEST);
        encabezado.add(nombreSistema, BorderLayout.EAST);
        principal.add(encabezado, BorderLayout.NORTH);

        JPanel contenedor = new JPanel(new BorderLayout(15, 20));
        contenedor.setBackground(BLANCO);
        contenedor.setBorder(BorderFactory.createCompoundBorder(
            new BordeRedondeado(NEGRO, 2, 20),
            new EmptyBorder(20, 25, 20, 25)
        ));

        JPanel informacion = new JPanel(new GridLayout(2, 3, 20, 15));
        informacion.setBackground(BLANCO);

        etiquetaIdentificador = crearEtiqueta("Identificador: " + reporte.obtenerIdReporte());
        etiquetaFecha = crearEtiqueta("Fecha: " + reporte.obtenerFechaReporte());
        etiquetaCantidadVentas = crearEtiqueta(
            "Ventas: " + reporte.calcularCantidadVentas()
        );
        etiquetaTotal = crearEtiqueta(
            "Total recaudado: " + String.format("$%.2f", reporte.calcularTotalVentas())
        );
        etiquetaPromedio = crearEtiqueta(
            "Promedio por venta: " + String.format("$%.2f", reporte.calcularPromedioVenta())
        );

        informacion.add(etiquetaIdentificador);
        informacion.add(etiquetaFecha);
        informacion.add(etiquetaCantidadVentas);
        informacion.add(etiquetaTotal);
        informacion.add(etiquetaPromedio);

        JLabel tituloTabla = crearEtiqueta("Tickets del día");
        tituloTabla.setFont(new Font("SansSerif", Font.BOLD, 19));

        modeloTickets = new DefaultTableModel(
            new String[]{"Identificador", "Hora", "Importe", "Método de pago", "Ver ticket"},
            0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return columna == 4;
            }
        };

        tablaTickets = new JTable(modeloTickets);
        configurarTabla();

        JScrollPane scroll = new JScrollPane(tablaTickets);
        scroll.setBorder(BorderFactory.createLineBorder(NEGRO, 2));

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

    private JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("SansSerif", Font.PLAIN, 16));
        etiqueta.setForeground(NEGRO);
        return etiqueta;
    }

    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.PLAIN, 15));
        boton.setForeground(NEGRO);
        boton.setBackground(BLANCO);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createCompoundBorder(
            new BordeRedondeado(NEGRO, 2, 15),
            new EmptyBorder(10, 20, 10, 20)
        ));
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(new Color(235, 235, 235));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(BLANCO);
            }
        });
        return boton;
    }

    private void configurarTabla() {
        tablaTickets.setFont(new Font("SansSerif", Font.PLAIN, 14));
        tablaTickets.setForeground(NEGRO);
        tablaTickets.setBackground(BLANCO);
        tablaTickets.setRowHeight(42);
        tablaTickets.setGridColor(NEGRO);
        tablaTickets.setShowGrid(true);
        tablaTickets.setFillsViewportHeight(true);
        tablaTickets.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        tablaTickets.getTableHeader().setFont(
            new Font("SansSerif", Font.BOLD, 14)
        );
        tablaTickets.getTableHeader().setForeground(NEGRO);
        tablaTickets.getTableHeader().setBackground(BLANCO);
        tablaTickets.getTableHeader().setReorderingAllowed(false);
        tablaTickets.getTableHeader().setResizingAllowed(false);

        tablaTickets.getColumnModel().getColumn(4).setCellRenderer(
            new RenderizadorBoton()
        );
        tablaTickets.getColumnModel().getColumn(4).setCellEditor(
            new EditorBoton()
        );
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
        area.setForeground(NEGRO);

        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(650, 420));

        JOptionPane.showMessageDialog(
            this,
            scroll,
            "Detalle del ticket",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private class RenderizadorBoton extends JButton implements TableCellRenderer {
        public RenderizadorBoton() {
            setText("Ver ticket");
            setOpaque(true);
            setForeground(NEGRO);
            setBackground(BLANCO);
            setFont(new Font("SansSerif", Font.PLAIN, 13));
            setBorder(BorderFactory.createLineBorder(NEGRO));
        }

        @Override
        public Component getTableCellRendererComponent(
            JTable tabla, Object valor, boolean seleccionado,
            boolean tieneFoco, int fila, int columna
        ) {
            return this;
        }
    }

    private class EditorBoton extends AbstractCellEditor implements TableCellEditor {
        private final JButton boton = new JButton("Ver ticket");
        private int filaSeleccionada;

        public EditorBoton() {
            boton.setForeground(NEGRO);
            boton.setBackground(BLANCO);
            boton.setFont(new Font("SansSerif", Font.PLAIN, 13));
            boton.setBorder(BorderFactory.createLineBorder(NEGRO));

            boton.addActionListener(e -> {
                int filaModelo = tablaTickets.convertRowIndexToModel(
                    filaSeleccionada
                );
                fireEditingStopped();

                if (accionVerTicket != null) {
                    accionVerTicket.accept(filaModelo);
                }
            });
        }

        @Override
        public Component getTableCellEditorComponent(
            JTable tabla, Object valor, boolean seleccionado,
            int fila, int columna
        ) {
            filaSeleccionada = fila;
            return boton;
        }

        @Override
        public Object getCellEditorValue() {
            return "Ver ticket";
        }
    }

    private static class BordeRedondeado extends javax.swing.border.AbstractBorder {
        private final Color color;
        private final int grosor;
        private final int radio;

        public BordeRedondeado(Color color, int grosor, int radio) {
            this.color = color;
            this.grosor = grosor;
            this.radio = radio;
        }

        @Override
        public void paintBorder(
            Component componente, Graphics grafico,
            int x, int y, int ancho, int alto
        ) {
            Graphics2D g2 = (Graphics2D) grafico.create();
            g2.setColor(color);
            g2.setStroke(new BasicStroke(grosor));
            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );
            g2.drawRoundRect(
                x + grosor / 2, y + grosor / 2,
                ancho - grosor, alto - grosor, radio, radio
            );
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
