package codigoFuente.vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import codigoFuente.utilidades.ConfiguracionSistema;

public class VentanaPrincipal extends JFrame {
    private JPanel panelPrincipal;
    private JButton botonNuevaVenta;
    private JButton botonInventario;
    private JButton botonProductosServicios;
    private JButton botonReportes;
    private JButton botonSalir;

    public VentanaPrincipal() {
        configurarVentana();
        inicializarComponentes();
    }

    public void configurarVentana() {
        setTitle(ConfiguracionSistema.NOMBRE_SISTEMA);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setMinimumSize(new Dimension(800, 600));
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
    }

    public void inicializarComponentes() {
        panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(ConfiguracionSistema.COLOR_FONDO);
        panelPrincipal.add(crearEncabezado(), BorderLayout.NORTH);
        panelPrincipal.add(crearContenido(), BorderLayout.CENTER);
        setContentPane(panelPrincipal);
    }

    public JPanel crearEncabezado() {
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(ConfiguracionSistema.COLOR_PRINCIPAL);
        encabezado.setBorder(new EmptyBorder(20, 40, 20, 40));
        JLabel etiquetaMenu = new JLabel("Menú Principal");
        etiquetaMenu.setFont(new Font("SansSerif", Font.BOLD, 23));
        etiquetaMenu.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);
        JLabel etiquetaNombre = new JLabel(ConfiguracionSistema.NOMBRE_SISTEMA);
        etiquetaNombre.setFont(new Font("SansSerif", Font.BOLD, 23));
        etiquetaNombre.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);
        encabezado.add(etiquetaMenu, BorderLayout.WEST);
        encabezado.add(etiquetaNombre, BorderLayout.EAST);
        return encabezado;
    }

    public JPanel crearContenido() {
        JPanel contenido = new JPanel(new BorderLayout(0, 30));
        contenido.setBackground(ConfiguracionSistema.COLOR_FONDO);
        contenido.setBorder(new EmptyBorder(30, 45, 30, 45));
        JPanel panelBienvenida = new JPanel();
        panelBienvenida.setLayout(new BoxLayout(panelBienvenida, BoxLayout.Y_AXIS));
        panelBienvenida.setBackground(ConfiguracionSistema.COLOR_FONDO);
        JLabel etiquetaBienvenida = new JLabel("Bienvenido al sistema de punto de venta");
        etiquetaBienvenida.setFont(new Font("SansSerif", Font.BOLD, 22));
        etiquetaBienvenida.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        JLabel etiquetaDescripcion = new JLabel("Desde aquí puedes acceder a las diferentes áreas del sistema.");
        etiquetaDescripcion.setFont(new Font("SansSerif", Font.PLAIN, 20));
        etiquetaDescripcion.setForeground(ConfiguracionSistema.COLOR_10);
        panelBienvenida.add(etiquetaBienvenida);
        panelBienvenida.add(Box.createVerticalStrut(12));
        panelBienvenida.add(etiquetaDescripcion);
        JPanel panelOpciones = new JPanel(new GridLayout(2, 2, 45, 20));
        panelOpciones.setBackground(ConfiguracionSistema.COLOR_FONDO);
        botonNuevaVenta = crearBotonOpcion("Nueva venta", "Acceder al apartado para realizar una venta.");
        botonInventario = crearBotonOpcion("Inventario", "Consultar los productos e insumos disponibles.");
        botonProductosServicios = crearBotonOpcion("Productos y servicios", "Administrar productos, servicios,<br>categorías, insumos y descuentos.");
        botonReportes = crearBotonOpcion("Reporte de ventas", "Consultar reportes y estadísticas de ventas.");
        panelOpciones.add(botonNuevaVenta);
        panelOpciones.add(botonInventario);
        panelOpciones.add(botonProductosServicios);
        panelOpciones.add(botonReportes);
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelInferior.setBackground(ConfiguracionSistema.COLOR_FONDO);
        botonSalir = new JButton("Salir del sistema");
        botonSalir.setFont(new Font("SansSerif", Font.BOLD, 19));
        botonSalir.setForeground(ConfiguracionSistema.COLOR_10);
        botonSalir.setBackground(Color.WHITE);
        botonSalir.setFocusPainted(false);
        botonSalir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botonSalir.setOpaque(true);
        botonSalir.setContentAreaFilled(true);
        botonSalir.setBorder(BorderFactory.createLineBorder(ConfiguracionSistema.COLOR_10, 2, true));
        botonSalir.setPreferredSize(new Dimension(280, 60));
        agregarEfectoHover(botonSalir);
        panelInferior.add(botonSalir);
        contenido.add(panelBienvenida, BorderLayout.NORTH);
        contenido.add(panelOpciones, BorderLayout.CENTER);
        contenido.add(panelInferior, BorderLayout.SOUTH);
        return contenido;
    }

    public JButton crearBotonOpcion(String titulo, String descripcion) {
        JButton boton = new JButton("<html><div style='text-align:left;'>" + "<b>" + titulo + "</b><br><br>" + descripcion + "</div></html>");
        boton.setFont(new Font("SansSerif", Font.PLAIN, 19));
        boton.setHorizontalAlignment(SwingConstants.LEFT);
        boton.setVerticalAlignment(SwingConstants.CENTER);
        boton.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        boton.setBackground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(ConfiguracionSistema.COLOR_9, 2, true), new EmptyBorder(15, 24, 15, 24)));
        agregarEfectoHover(boton);
        return boton;
    }

    public void agregarEfectoHover(JButton boton) {
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (boton.isEnabled()) {
                    boton.setBackground(ConfiguracionSistema.COLOR_3);
                    boton.setContentAreaFilled(true);
                }
            }
            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(Color.WHITE);
            }
        });
    }

    public JButton obtenerBotonNuevaVenta() {
        return botonNuevaVenta;
    }

    public JButton obtenerBotonInventario() {
        return botonInventario;
    }

    public JButton obtenerBotonProductosServicios() {
        return botonProductosServicios;
    }

    public JButton obtenerBotonReportes() {
        return botonReportes;
    }

    public JButton obtenerBotonSalir() {
        return botonSalir;
    }
}
