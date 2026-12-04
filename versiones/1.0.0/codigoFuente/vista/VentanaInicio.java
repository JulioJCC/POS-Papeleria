package codigoFuente.vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import codigoFuente.utilidades.ConfiguracionSistema;

public class VentanaInicio extends JFrame {
    private JPanel panelPrincipal;
    private JButton botonEntrar;

    public VentanaInicio() {
        configurarVentana();
        inicializarComponentes();
    }

    public void configurarVentana() {
        setTitle(ConfiguracionSistema.NOMBRE_SISTEMA);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 750);
        setMinimumSize(new Dimension(800, 600));
        setLocationRelativeTo(null);
        setResizable(true);
    }

    public void inicializarComponentes() {
        panelPrincipal = new JPanel(new GridBagLayout());
        panelPrincipal.setBackground(ConfiguracionSistema.COLOR_1);
        panelPrincipal.setBorder(new EmptyBorder(30, 30, 30, 30));
        JPanel panelTarjeta = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Fondo de la tarjeta
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 32, 32);
                // Borde oscuro de la tarjeta
                g2.setColor(ConfiguracionSistema.COLOR_9);
                g2.setStroke(new BasicStroke(2.5f));
                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 32, 32);
                g2.dispose();
            }
        };
        panelTarjeta.setOpaque(false);
        panelTarjeta.setLayout(new BoxLayout(panelTarjeta, BoxLayout.Y_AXIS));
        panelTarjeta.setBorder(new EmptyBorder(35, 30, 30, 30));
        panelTarjeta.setPreferredSize(new Dimension(600, 325));
        JLabel etiquetaTipoSistema = new JLabel("Sistema de gestión comercial");
        etiquetaTipoSistema.setFont(new Font("SansSerif", Font.PLAIN, 19));
        etiquetaTipoSistema.setForeground(ConfiguracionSistema.COLOR_7);
        etiquetaTipoSistema.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel etiquetaNombreSistema = new JLabel(ConfiguracionSistema.NOMBRE_SISTEMA);
        etiquetaNombreSistema.setFont(new Font("SansSerif", Font.BOLD, 28));
        etiquetaNombreSistema.setForeground(ConfiguracionSistema.COLOR_11);
        etiquetaNombreSistema.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel etiquetaDescripcion = new JLabel("Administra tus ventas, productos, inventario y reportes.");
        etiquetaDescripcion.setFont(new Font("SansSerif", Font.PLAIN, 17));
        etiquetaDescripcion.setForeground(ConfiguracionSistema.COLOR_10);
        etiquetaDescripcion.setAlignmentX(Component.CENTER_ALIGNMENT);
        botonEntrar = new JButton("Entrar al sistema");
        botonEntrar.setFont(new Font("SansSerif", Font.BOLD, 19));
        botonEntrar.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);
        botonEntrar.setBackground(ConfiguracionSistema.COLOR_BOTON);
        botonEntrar.setFocusPainted(false);
        botonEntrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botonEntrar.setOpaque(true);
        botonEntrar.setContentAreaFilled(true);
        botonEntrar.setBorder(BorderFactory.createLineBorder(ConfiguracionSistema.COLOR_10, 2, true));
        botonEntrar.setPreferredSize(new Dimension(280, 60));
        botonEntrar.setMinimumSize(new Dimension(280, 60));
        botonEntrar.setMaximumSize(new Dimension(280, 60));
        botonEntrar.setAlignmentX(Component.CENTER_ALIGNMENT);
        botonEntrar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                botonEntrar.setBackground(ConfiguracionSistema.COLOR_7);
                botonEntrar.setBorder(BorderFactory.createLineBorder(ConfiguracionSistema.COLOR_9, 2, true));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                botonEntrar.setBackground(ConfiguracionSistema.COLOR_BOTON);
                botonEntrar.setBorder(BorderFactory.createLineBorder(ConfiguracionSistema.COLOR_10, 2, true));
            }
        });
        panelTarjeta.add(etiquetaTipoSistema);
        panelTarjeta.add(Box.createVerticalStrut(32));
        panelTarjeta.add(etiquetaNombreSistema);
        panelTarjeta.add(Box.createVerticalStrut(30));
        panelTarjeta.add(etiquetaDescripcion);
        panelTarjeta.add(Box.createVerticalGlue());
        panelTarjeta.add(botonEntrar);
        panelPrincipal.add(panelTarjeta);
        add(panelPrincipal);
    }

    public JButton obtenerBotonEntrar() {
        return botonEntrar;
    }
}
