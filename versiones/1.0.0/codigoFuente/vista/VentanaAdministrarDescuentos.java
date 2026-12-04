package codigoFuente.vista;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.function.IntConsumer;

import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.utilidades.ConfiguracionSistema;

public class VentanaAdministrarDescuentos extends JFrame {
    private JButton botonRegistrar, botonMenuPrincipal, botonAnterior, botonSiguiente;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JLabel etiquetaPagina;
    private IntConsumer accionModificar;

    public VentanaAdministrarDescuentos() {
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
        JPanel principal = new JPanel(new BorderLayout());
        principal.setBackground(ConfiguracionSistema.COLOR_FONDO);
        principal.add(crearEncabezado(), BorderLayout.NORTH);
        principal.add(crearContenido(), BorderLayout.CENTER);
        setContentPane(principal);
    }

    public JPanel crearEncabezado() {
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(ConfiguracionSistema.COLOR_PRINCIPAL);
        encabezado.setBorder(new EmptyBorder(20, 40, 20, 40));
        JLabel titulo = new JLabel("Administrar Descuentos");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 23));
        titulo.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);
        JLabel nombre = new JLabel(ConfiguracionSistema.NOMBRE_SISTEMA);
        nombre.setFont(new Font("SansSerif", Font.BOLD, 23));
        nombre.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);
        encabezado.add(titulo, BorderLayout.WEST);
        encabezado.add(nombre, BorderLayout.EAST);
        return encabezado;
    }

    public JPanel crearContenido() {
        JPanel contenido = new JPanel(new BorderLayout());
        contenido.setBackground(ConfiguracionSistema.COLOR_FONDO);
        contenido.setBorder(new EmptyBorder(20, 45, 25, 45));
        JPanel administrador = new JPanel(new BorderLayout(0, 15));
        administrador.setBackground(Color.WHITE);
        administrador.setBorder(new CompoundBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 2, true), new EmptyBorder(15, 12, 15, 12)));
        JLabel titulo = new JLabel("Descuentos", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 21));
        titulo.setForeground(ConfiguracionSistema.COLOR_11);
        administrador.add(titulo, BorderLayout.NORTH);
        administrador.add(crearAreaTabla(), BorderLayout.CENTER);
        contenido.add(administrador, BorderLayout.CENTER);
        return contenido;
    }

    public JPanel crearAreaTabla() {
        JPanel area = new JPanel(new BorderLayout(15, 15));
        area.setBackground(Color.WHITE);
        JPanel barra = new JPanel(new BorderLayout());
        barra.setBackground(Color.WHITE);
        barra.setBorder(new EmptyBorder(15, 70, 0, 70));
        botonRegistrar = crearBoton("Registrar", 220, 52);
        botonMenuPrincipal = crearBoton("Menú principal", 220, 52);
        barra.add(botonRegistrar, BorderLayout.WEST);
        barra.add(botonMenuPrincipal, BorderLayout.EAST);
        area.add(barra, BorderLayout.NORTH);
        area.add(crearPanelTabla(), BorderLayout.CENTER);
        return area;
    }

    public JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setBackground(Color.WHITE);
        botonAnterior = crearBoton("←", 50, 55);
        botonSiguiente = crearBoton("→", 50, 55);
        modeloTabla = new DefaultTableModel(new Object[]{"Identificador", "Nombre", "Porcentaje", "Modificar Datos"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return columna == 3;
            }
        };
        tabla = new JTable(modeloTabla);
        configurarTabla();
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 2, true));
        scroll.getViewport().setBackground(Color.WHITE);
        etiquetaPagina = new JLabel("", SwingConstants.CENTER);
        etiquetaPagina.setFont(new Font("SansSerif", Font.PLAIN, 13));
        etiquetaPagina.setForeground(ConfiguracionSistema.COLOR_10);
        JPanel centro = new JPanel(new BorderLayout(0, 5));
        centro.setBackground(Color.WHITE);
        centro.add(scroll, BorderLayout.CENTER);
        centro.add(etiquetaPagina, BorderLayout.SOUTH);
        panel.add(botonAnterior, BorderLayout.WEST);
        panel.add(centro, BorderLayout.CENTER);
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
        tabla.setSelectionBackground(ConfiguracionSistema.COLOR_2);
        tabla.setSelectionForeground(ConfiguracionSistema.COLOR_11);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tabla.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 18));
        tabla.getTableHeader().setBackground(ConfiguracionSistema.COLOR_3);
        tabla.getTableHeader().setForeground(ConfiguracionSistema.COLOR_11);
        tabla.getTableHeader().setBorder(new MatteBorder(0, 0, 2, 0, ConfiguracionSistema.COLOR_9));
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.getTableHeader().setResizingAllowed(false);
    }

    public JButton crearBoton(String texto, int ancho, int alto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.BOLD, 17));
        boton.setForeground(ConfiguracionSistema.COLOR_10);
        boton.setBackground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setBorder(new LineBorder(ConfiguracionSistema.COLOR_10, 2, true));
        boton.setPreferredSize(new Dimension(ancho, alto));
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (boton.isEnabled()) {
                    boton.setBackground(ConfiguracionSistema.COLOR_3);
                    boton.setBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 2, true));
                }
            }
            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(Color.WHITE);
                boton.setBorder(new LineBorder(ConfiguracionSistema.COLOR_10, 2, true));
            }
        });
        return boton;
    }

    public void mostrarDescuentos(List<Descuento> descuentos) {
        modeloTabla.setRowCount(0);
        for (Descuento descuento : descuentos) {
            modeloTabla.addRow(new Object[]{descuento.obtenerIdDescuento(), descuento.obtenerNombreDescuento(), String.format("%.2f %%", descuento.obtenerPorcentajeDescuento()), "Modificar"});
        }
        TableColumn columna = tabla.getColumnModel().getColumn(3);
        columna.setCellRenderer(new BotonRenderer());
        columna.setCellEditor(new BotonEditor());
        tabla.getColumnModel().getColumn(0).setPreferredWidth(160);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(300);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(180);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(190);
    }

    public void actualizarPaginacion(boolean anterior, boolean siguiente, int pagina, int total) {
        botonAnterior.setVisible(anterior);
        botonSiguiente.setVisible(siguiente);
        etiquetaPagina.setText(total == 0 ? "No hay registros disponibles" : "Página " + (pagina + 1) + " de " + total);
        revalidate();
        repaint();
    }

    public void establecerAccionModificar(IntConsumer accion) {
        accionModificar = accion;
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

    public class BotonRenderer extends JButton implements TableCellRenderer {
        BotonRenderer() {
            setText("Modificar");
            setFont(new Font("SansSerif", Font.BOLD, 15));
            setForeground(ConfiguracionSistema.COLOR_10);
            setBackground(Color.WHITE);
            setFocusPainted(false);
            setOpaque(true);
            setBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 2, true));
        }
        @Override
        public Component getTableCellRendererComponent(JTable t, Object v, boolean s, boolean f, int fila, int columna) {
            setBackground(s ? ConfiguracionSistema.COLOR_2 : Color.WHITE);
            return this;
        }
    }

    public class BotonEditor extends AbstractCellEditor implements TableCellEditor {
        private final JButton boton = new JButton("Modificar");
        private int fila;
        BotonEditor() {
            boton.setFont(new Font("SansSerif", Font.BOLD, 15));
            boton.setForeground(ConfiguracionSistema.COLOR_10);
            boton.setBackground(Color.WHITE);
            boton.setFocusPainted(false);
            boton.setOpaque(true);
            boton.setBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 2, true));
            boton.addActionListener(e -> {
                fireEditingStopped();
                if (accionModificar != null) {
                    accionModificar.accept(fila);
                }
            });
        }
        @Override
        public Component getTableCellEditorComponent(JTable t, Object v, boolean s, int fila, int columna) {
            this.fila = fila;
            return boton;
        }
        @Override
        public Object getCellEditorValue() {
            return "Modificar";
        }
    }
}
