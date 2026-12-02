
package codigoFuente.vista;

import codigoFuente.utilidades.ConfiguracionSistema;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class VentanaProductosServicios extends JFrame {
    private JButton botonAdministrarProductosServicios;
    private JButton botonDescuentos;
    private JButton botonCategorias;
    private JButton botonInsumos;
    private JButton botonMenuPrincipal;

    public VentanaProductosServicios() {
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle(ConfiguracionSistema.NOMBRE_SISTEMA);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setMinimumSize(new Dimension(800, 600));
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

        JLabel etiquetaTitulo = new JLabel("Productos y Servicios");
        etiquetaTitulo.setFont(new Font("SansSerif", Font.BOLD, 23));
        etiquetaTitulo.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);

        JLabel etiquetaNombre = new JLabel(ConfiguracionSistema.NOMBRE_SISTEMA);
        etiquetaNombre.setFont(new Font("SansSerif", Font.BOLD, 23));
        etiquetaNombre.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);

        encabezado.add(etiquetaTitulo, BorderLayout.WEST);
        encabezado.add(etiquetaNombre, BorderLayout.EAST);

        return encabezado;
    }

    private JPanel crearContenido() {
        JPanel contenido = new JPanel(new BorderLayout(0, 35));
        contenido.setBackground(ConfiguracionSistema.COLOR_FONDO);
        contenido.setBorder(new EmptyBorder(60, 45, 35, 45));

        JPanel panelOpciones = new JPanel(new GridLayout(2, 2, 45, 20));
        panelOpciones.setBackground(ConfiguracionSistema.COLOR_FONDO);

        botonAdministrarProductosServicios = crearBotonOpcion(
            "Administrar productos y servicios",
            "Acceder al apartado de administración."
        );

        botonDescuentos = crearBotonOpcion(
            "Descuentos",
            "Administra los descuentos del sistema."
        );

        botonCategorias = crearBotonOpcion(
            "Categorías",
            "Administra las categorías de los productos."
        );

        botonInsumos = crearBotonOpcion(
            "Insumos",
            "Administra los insumos usados en los servicios."
        );

        panelOpciones.add(botonAdministrarProductosServicios);
        panelOpciones.add(botonDescuentos);
        panelOpciones.add(botonCategorias);
        panelOpciones.add(botonInsumos);

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelInferior.setBackground(ConfiguracionSistema.COLOR_FONDO);

        botonMenuPrincipal = new JButton("Menú principal");
        botonMenuPrincipal.setFont(new Font("SansSerif", Font.PLAIN, 19));
        botonMenuPrincipal.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        botonMenuPrincipal.setBackground(Color.WHITE);
        botonMenuPrincipal.setFocusPainted(false);
        botonMenuPrincipal.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botonMenuPrincipal.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                ConfiguracionSistema.COLOR_TEXTO,
                2,
                true
            ),
            new EmptyBorder(10, 25, 10, 25)
        ));
        botonMenuPrincipal.setPreferredSize(new Dimension(280, 60));

        agregarEfectoHover(botonMenuPrincipal);
        panelInferior.add(botonMenuPrincipal);

        contenido.add(panelOpciones, BorderLayout.CENTER);
        contenido.add(panelInferior, BorderLayout.SOUTH);

        return contenido;
    }

    private JButton crearBotonOpcion(String titulo, String descripcion) {
        JButton boton = new JButton(
            "<html><div style='text-align:left;'>"
            + "<b>" + titulo + "</b><br><br>"
            + descripcion
            + "</div></html>"
        );

        boton.setFont(new Font("SansSerif", Font.PLAIN, 19));
        boton.setHorizontalAlignment(SwingConstants.LEFT);
        boton.setVerticalAlignment(SwingConstants.CENTER);
        boton.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        boton.setBackground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                ConfiguracionSistema.COLOR_TEXTO,
                2,
                true
            ),
            new EmptyBorder(15, 24, 15, 24)
        ));

        agregarEfectoHover(boton);

        return boton;
    }

    private void agregarEfectoHover(JButton boton) {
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

    public JButton obtenerBotonAdministrarProductosServicios() {
        return botonAdministrarProductosServicios;
    }

    public JButton obtenerBotonDescuentos() {
        return botonDescuentos;
    }

    public JButton obtenerBotonCategorias() {
        return botonCategorias;
    }

    public JButton obtenerBotonInsumos() {
        return botonInsumos;
    }

    public JButton obtenerBotonMenuPrincipal() {
        return botonMenuPrincipal;
    }
}
