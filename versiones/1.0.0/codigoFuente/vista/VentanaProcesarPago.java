package codigoFuente.vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

import codigoFuente.utilidades.ConfiguracionSistema;

public class VentanaProcesarPago extends JFrame {
    private JLabel etiquetaTotal;
    private JComboBox<String> selectorMetodoPago;
    private JPanel panelCampos;
    private CardLayout distribucionCampos;
    private JTextField campoCantidadRecibida;
    private JTextField campoNumeroTarjeta;
    private JTextField campoReferencia;
    private JButton botonConfirmar;
    private JButton botonCancelar;

    public VentanaProcesarPago(double total) {
        configurarVentana();
        inicializarComponentes(total);
        configurarEventos();
    }

    public void configurarVentana() {
        setTitle("Procesar pago - " + ConfiguracionSistema.NOMBRE_SISTEMA);
        setSize(550, 480);
        setMinimumSize(new Dimension(500, 430));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
    }

    public void inicializarComponentes(double total) {
        JPanel panelPrincipal = new JPanel(new BorderLayout(20, 20));
        panelPrincipal.setBackground(ConfiguracionSistema.COLOR_FONDO);
        panelPrincipal.setBorder(new EmptyBorder(25, 30, 25, 30));
        JPanel panelEncabezado = new JPanel(new BorderLayout());
        panelEncabezado.setBackground(ConfiguracionSistema.COLOR_PRINCIPAL);
        panelEncabezado.setBorder(new EmptyBorder(12, 15, 12, 15));
        JLabel titulo = new JLabel("Procesar pago");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);
        JLabel nombreSistema = new JLabel(ConfiguracionSistema.NOMBRE_SISTEMA);
        nombreSistema.setFont(new Font("Arial", Font.PLAIN, 13));
        nombreSistema.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);
        panelEncabezado.add(titulo, BorderLayout.WEST);
        panelEncabezado.add(nombreSistema, BorderLayout.EAST);
        panelEncabezado.setBorder(BorderFactory.createCompoundBorder(new LineBorder(ConfiguracionSistema.COLOR_10, 1), new EmptyBorder(12, 15, 12, 15)));
        JPanel panelContenido = new JPanel();
        panelContenido.setLayout(new BoxLayout(panelContenido, BoxLayout.Y_AXIS));
        panelContenido.setBackground(ConfiguracionSistema.COLOR_FONDO);
        etiquetaTotal = new JLabel(String.format("Total a pagar: $%.2f", total));
        etiquetaTotal.setFont(new Font("Arial", Font.BOLD, 22));
        etiquetaTotal.setForeground(ConfiguracionSistema.COLOR_PRINCIPAL);
        JLabel etiquetaMetodo = crearEtiqueta("Método de pago");
        selectorMetodoPago = new JComboBox<>(new String[]{"Efectivo", "Tarjeta", "Transferencia"});
        selectorMetodoPago.setFont(new Font("Arial", Font.PLAIN, 15));
        selectorMetodoPago.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        selectorMetodoPago.setBackground(Color.WHITE);
        selectorMetodoPago.setBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 1, true));
        selectorMetodoPago.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        distribucionCampos = new CardLayout();
        panelCampos = new JPanel(distribucionCampos);
        panelCampos.setBackground(ConfiguracionSistema.COLOR_FONDO);
        panelCampos.add(crearPanelEfectivo(), "Efectivo");
        panelCampos.add(crearPanelTarjeta(), "Tarjeta");
        panelCampos.add(crearPanelTransferencia(), "Transferencia");
        panelContenido.add(etiquetaTotal);
        panelContenido.add(Box.createVerticalStrut(25));
        panelContenido.add(etiquetaMetodo);
        panelContenido.add(Box.createVerticalStrut(7));
        panelContenido.add(selectorMetodoPago);
        panelContenido.add(Box.createVerticalStrut(25));
        panelContenido.add(panelCampos);
        botonConfirmar = crearBoton("Confirmar pago");
        botonCancelar = crearBoton("Cancelar");
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panelBotones.setBackground(ConfiguracionSistema.COLOR_FONDO);
        panelBotones.add(botonCancelar);
        panelBotones.add(botonConfirmar);
        panelPrincipal.add(panelEncabezado, BorderLayout.NORTH);
        panelPrincipal.add(panelContenido, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        add(panelPrincipal);
    }

    public JPanel crearPanelEfectivo() {
        JPanel panel = crearPanelCampos();
        JLabel etiqueta = crearEtiqueta("Cantidad recibida");
        campoCantidadRecibida = crearCampo();
        panel.add(etiqueta);
        panel.add(Box.createVerticalStrut(7));
        panel.add(campoCantidadRecibida);
        return panel;
    }

    public JPanel crearPanelTarjeta() {
        JPanel panel = crearPanelCampos();
        JLabel etiqueta = crearEtiqueta("Número de tarjeta");
        campoNumeroTarjeta = crearCampo();
        panel.add(etiqueta);
        panel.add(Box.createVerticalStrut(7));
        panel.add(campoNumeroTarjeta);
        return panel;
    }

    public JPanel crearPanelTransferencia() {
        JPanel panel = crearPanelCampos();
        JLabel etiqueta = crearEtiqueta("Número de referencia");
        campoReferencia = crearCampo();
        panel.add(etiqueta);
        panel.add(Box.createVerticalStrut(7));
        panel.add(campoReferencia);
        return panel;
    }

    public JPanel crearPanelCampos() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 1, true), new EmptyBorder(15, 15, 15, 15)));
        return panel;
    }

    public JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("Arial", Font.BOLD, 14));
        etiqueta.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        return etiqueta;
    }

    public JTextField crearCampo() {
        JTextField campo = new JTextField();
        campo.setFont(new Font("Arial", Font.PLAIN, 15));
        campo.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        campo.setBackground(Color.WHITE);
        campo.setBorder(BorderFactory.createCompoundBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 1, true), new EmptyBorder(5, 8, 5, 8)));
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        return campo;
    }

    public JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 13));
        boton.setForeground(ConfiguracionSistema.COLOR_10);
        boton.setBackground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(new LineBorder(ConfiguracionSistema.COLOR_10, 2, true));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setPreferredSize(new Dimension(165, 38));
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                boton.setBackground(ConfiguracionSistema.COLOR_3);
                boton.setBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 2, true));
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                boton.setBackground(Color.WHITE);
                boton.setBorder(new LineBorder(ConfiguracionSistema.COLOR_10, 2, true));
            }
        });
        return boton;
    }

    public void configurarEventos() {
        selectorMetodoPago.addActionListener(e -> {
            String metodo = (String) selectorMetodoPago.getSelectedItem();
            distribucionCampos.show(panelCampos, metodo);
        });
    }

    public String obtenerMetodoPago() {
        return (String) selectorMetodoPago.getSelectedItem();
    }

    public String obtenerCantidadRecibida() {
        return campoCantidadRecibida.getText().trim();
    }

    public String obtenerNumeroTarjeta() {
        return campoNumeroTarjeta.getText().trim();
    }

    public String obtenerReferencia() {
        return campoReferencia.getText().trim();
    }

    public JButton obtenerBotonConfirmar() {
        return botonConfirmar;
    }

    public JButton obtenerBotonCancelar() {
        return botonCancelar;
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Validación de pago", JOptionPane.WARNING_MESSAGE);
    }

    public void mostrarConfirmacion(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Venta procesada", JOptionPane.INFORMATION_MESSAGE);
    }
}