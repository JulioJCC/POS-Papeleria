
package codigoFuente.vista;

import codigoFuente.modelo.Insumo;
import codigoFuente.modelo.articulo.Producto;
import codigoFuente.utilidades.ConfiguracionSistema;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

public class VentanaInventario extends JFrame {
    private JButton botonProductos;
    private JButton botonInsumos;
    private JButton botonMenuPrincipal;
    private JButton botonAnterior;
    private JButton botonSiguiente;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JLabel etiquetaPagina;

    public VentanaInventario() {
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle(ConfiguracionSistema.NOMBRE_SISTEMA);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setMinimumSize(new Dimension(900, 650));
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(ConfiguracionSistema.COLOR_FONDO);
        panelPrincipal.add(crearEncabezado(), BorderLayout.NORTH);
        panelPrincipal.add(crearContenido(), BorderLayout.CENTER);
        setContentPane(panelPrincipal);
    }

    private JPanel crearEncabezado() {
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(ConfiguracionSistema.COLOR_PRINCIPAL);
        encabezado.setBorder(new EmptyBorder(20, 40, 20, 40));

        JLabel titulo = new JLabel("Inventario");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 23));
        titulo.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);

        JLabel nombreSistema = new JLabel(ConfiguracionSistema.NOMBRE_SISTEMA);
        nombreSistema.setFont(new Font("SansSerif", Font.BOLD, 23));
        nombreSistema.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);

        encabezado.add(titulo, BorderLayout.WEST);
        encabezado.add(nombreSistema, BorderLayout.EAST);
        return encabezado;
    }

    private JPanel crearContenido() {
        JPanel contenido = new JPanel(new BorderLayout());
        contenido.setBackground(ConfiguracionSistema.COLOR_FONDO);
        contenido.setBorder(new EmptyBorder(20, 45, 25, 45));

        JPanel panelInventario = new JPanel(new BorderLayout(0, 15));
        panelInventario.setBackground(Color.WHITE);
        panelInventario.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(ConfiguracionSistema.COLOR_TEXTO, 2, true),
            new EmptyBorder(0, 0, 15, 0)
        ));

        panelInventario.add(crearSelectorSeccion(), BorderLayout.NORTH);
        panelInventario.add(crearAreaTabla(), BorderLayout.CENTER);

        contenido.add(panelInventario, BorderLayout.CENTER);
        return contenido;
    }

    private JPanel crearSelectorSeccion() {
        JPanel selector = new JPanel(new GridLayout(1, 2, 3, 0));
        selector.setBackground(ConfiguracionSistema.COLOR_TEXTO);
        selector.setBorder(new EmptyBorder(0, 0, 3, 0));

        botonProductos = crearBotonSeccion("Productos");
        botonInsumos = crearBotonSeccion("Insumos");

        selector.add(botonProductos);
        selector.add(botonInsumos);
        return selector;
    }

    private JButton crearBotonSeccion(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.BOLD, 21));
        boton.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        boton.setBackground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));
        return boton;
    }

    private JPanel crearAreaTabla() {
        JPanel area = new JPanel(new BorderLayout(15, 15));
        area.setBackground(Color.WHITE);
        area.setBorder(new EmptyBorder(0, 12, 0, 12));

        area.add(crearBarraAcciones(), BorderLayout.NORTH);
        area.add(crearPanelTabla(), BorderLayout.CENTER);

        return area;
    }

    private JPanel crearBarraAcciones() {
        JPanel barra = new JPanel(new BorderLayout());
        barra.setBackground(Color.WHITE);
        barra.setBorder(new EmptyBorder(0, 70, 0, 70));

        botonMenuPrincipal = crearBotonAccion("Menú principal", 220, 52);

        barra.add(botonMenuPrincipal, BorderLayout.EAST);
        return barra;
    }

    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setBackground(Color.WHITE);

        botonAnterior = crearBotonFlecha("←");
        botonSiguiente = crearBotonFlecha("→");

        modeloTabla = new DefaultTableModel();
        tabla = new JTable(modeloTabla);
        configurarTabla();

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(new LineBorder(ConfiguracionSistema.COLOR_TEXTO, 2, true));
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

    private void configurarTabla() {
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 17));
        tabla.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        tabla.setBackground(Color.WHITE);
        tabla.setRowHeight(58);
        tabla.setFillsViewportHeight(true);
        tabla.setShowGrid(true);
        tabla.setGridColor(ConfiguracionSistema.COLOR_TEXTO);
        tabla.setIntercellSpacing(new Dimension(1, 1));
        tabla.setSelectionBackground(ConfiguracionSistema.COLOR_2);
        tabla.setSelectionForeground(ConfiguracionSistema.COLOR_TEXTO);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tabla.setDefaultEditor(Object.class, null);

        tabla.getTableHeader().setFont(new Font("SansSerif", Font.PLAIN, 18));
        tabla.getTableHeader().setBackground(Color.WHITE);
        tabla.getTableHeader().setForeground(ConfiguracionSistema.COLOR_TEXTO);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.getTableHeader().setResizingAllowed(false);
    }

    private JButton crearBotonAccion(String texto, int ancho, int alto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.PLAIN, 17));
        boton.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        boton.setBackground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(new LineBorder(ConfiguracionSistema.COLOR_TEXTO, 2, true));
        boton.setPreferredSize(new Dimension(ancho, alto));
        agregarEfectoHover(boton);
        return boton;
    }

    private JButton crearBotonFlecha(String texto) {
        JButton boton = crearBotonAccion(texto, 50, 55);
        boton.setFont(new Font("SansSerif", Font.BOLD, 25));
        return boton;
    }

    private void agregarEfectoHover(JButton boton) {
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (boton.isEnabled()) {
                    boton.setBackground(ConfiguracionSistema.COLOR_3);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(Color.WHITE);
            }
        });
    }

    public void mostrarProductos(List<Producto> productos, int indiceInicial) {
        modeloTabla.setRowCount(0);
        modeloTabla.setColumnIdentifiers(
            new Object[]{"Código", "Nombre", "Cantidad"}
        );

        for (Producto producto : productos) {
            modeloTabla.addRow(new Object[]{
                producto.obtenerCodigoProducto(),
                producto.obtenerNombreArticulo(),
                producto.obtenerCantidadProducto()
            });
        }

        ajustarAnchosColumnas();
    }

    public void mostrarInsumos(List<Insumo> insumos, int indiceInicial) {
        modeloTabla.setRowCount(0);
        modeloTabla.setColumnIdentifiers(
            new Object[]{"Identificador", "Nombre", "Cantidad"}
        );

        for (Insumo insumo : insumos) {
            modeloTabla.addRow(new Object[]{
                insumo.obtenerIdInsumo(),
                insumo.obtenerNombreInsumo(),
                Math.ceil(insumo.obtenerCantidadInsumo()) + " "
                    + insumo.obtenerUnidadDeMedidaInsumo()
            });
        }

        ajustarAnchosColumnas();
    }

    private void ajustarAnchosColumnas() {
        TableColumnModel columnas = tabla.getColumnModel();

        columnas.getColumn(0).setPreferredWidth(180);
        columnas.getColumn(1).setPreferredWidth(350);
        columnas.getColumn(2).setPreferredWidth(200);
    }

    public void actualizarPaginacion(
        boolean mostrarAnterior,
        boolean mostrarSiguiente,
        int paginaActual,
        int totalPaginas
    ) {
        botonAnterior.setVisible(mostrarAnterior);
        botonSiguiente.setVisible(mostrarSiguiente);

        if (totalPaginas > 0) {
            etiquetaPagina.setText(
                "Página " + (paginaActual + 1) + " de " + totalPaginas
            );
        } else {
            etiquetaPagina.setText("No hay registros disponibles");
        }

        revalidate();
        repaint();
    }

    public void actualizarSeccion(boolean mostrarProductos) {
        botonProductos.setBackground(
            mostrarProductos ? ConfiguracionSistema.COLOR_3 : Color.WHITE
        );
        botonInsumos.setBackground(
            mostrarProductos ? Color.WHITE : ConfiguracionSistema.COLOR_3
        );
    }

    public JButton obtenerBotonProductos() {
        return botonProductos;
    }

    public JButton obtenerBotonInsumos() {
        return botonInsumos;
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
}
