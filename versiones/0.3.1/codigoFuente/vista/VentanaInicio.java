package codigoFuente.vista;

import codigoFuente.utilidades.ConfiguracionSistema;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class VentanaInicio extends JFrame {
    private JPanel panelPrincipal;
    private JButton botonEntrar;
    public VentanaInicio() {
        configurarVentana();
        inicializarComponentes();
    }
    private void configurarVentana() {
        setTitle(ConfiguracionSistema.NOMBRE_SISTEMA);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 750);
        setMinimumSize(new Dimension(800, 600));
        setLocationRelativeTo(null);
        setResizable(true);
    }
    private void inicializarComponentes() {
        panelPrincipal = new JPanel(new GridBagLayout());
        panelPrincipal.setBackground(ConfiguracionSistema.COLOR_1);
        panelPrincipal.setBorder(new EmptyBorder(30, 30, 30, 30));
        JPanel panelTarjeta = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 32, 32);
                g2.setColor(ConfiguracionSistema.COLOR_TEXTO);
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
        etiquetaTipoSistema.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        etiquetaTipoSistema.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel etiquetaNombreSistema = new JLabel(ConfiguracionSistema.NOMBRE_SISTEMA);
        etiquetaNombreSistema.setFont(new Font("SansSerif", Font.BOLD, 25));
        etiquetaNombreSistema.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        etiquetaNombreSistema.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel etiquetaDescripcion = new JLabel("Administra tus ventas, productos, inventario y reportes.");
        etiquetaDescripcion.setFont(new Font("SansSerif", Font.PLAIN, 19));
        etiquetaDescripcion.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        etiquetaDescripcion.setAlignmentX(Component.CENTER_ALIGNMENT);
        botonEntrar = new JButton("Entrar al sistema");
        botonEntrar.setFont(new Font("SansSerif", Font.PLAIN, 19));
        botonEntrar.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        botonEntrar.setBackground(Color.WHITE);
        botonEntrar.setFocusPainted(false);
        botonEntrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botonEntrar.setBorder(BorderFactory.createLineBorder(ConfiguracionSistema.COLOR_TEXTO, 2, true));
        botonEntrar.setPreferredSize(new Dimension(280, 60));
        botonEntrar.setMinimumSize(new Dimension(280, 60));
        botonEntrar.setMaximumSize(new Dimension(280, 60));
        botonEntrar.setAlignmentX(Component.CENTER_ALIGNMENT);
        botonEntrar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                botonEntrar.setBackground(ConfiguracionSistema.COLOR_2);
                botonEntrar.setContentAreaFilled(true);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                botonEntrar.setBackground(Color.WHITE);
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
