
package codigoFuente.vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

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

    private void configurarVentana() {
        setTitle("Procesar pago - POS - Papelería");
        setSize(550, 480);
        setMinimumSize(new Dimension(500, 430));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
    }

    private void inicializarComponentes(double total) {
        JPanel panelPrincipal = new JPanel(new BorderLayout(20, 20));
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setBorder(new EmptyBorder(25, 30, 25, 30));

        JPanel panelEncabezado = new JPanel(new BorderLayout());
        panelEncabezado.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("Procesar pago");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel nombreSistema = new JLabel("POS - Papelería");
        nombreSistema.setFont(new Font("Arial", Font.PLAIN, 13));

        panelEncabezado.add(titulo, BorderLayout.WEST);
        panelEncabezado.add(nombreSistema, BorderLayout.EAST);
        panelEncabezado.setBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, Color.BLACK)
        );

        JPanel panelContenido = new JPanel();
        panelContenido.setLayout(new BoxLayout(panelContenido, BoxLayout.Y_AXIS));
        panelContenido.setBackground(Color.WHITE);

        etiquetaTotal = new JLabel(String.format("Total a pagar: $%.2f", total));
        etiquetaTotal.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel etiquetaMetodo = crearEtiqueta("Método de pago");

        selectorMetodoPago = new JComboBox<>(
            new String[]{"Efectivo", "Tarjeta", "Transferencia"}
        );
        selectorMetodoPago.setFont(new Font("Arial", Font.PLAIN, 15));
        selectorMetodoPago.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 38)
        );

        distribucionCampos = new CardLayout();
        panelCampos = new JPanel(distribucionCampos);
        panelCampos.setBackground(Color.WHITE);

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

        JPanel panelBotones = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );
        panelBotones.setBackground(Color.WHITE);
        panelBotones.add(botonCancelar);
        panelBotones.add(botonConfirmar);

        panelPrincipal.add(panelEncabezado, BorderLayout.NORTH);
        panelPrincipal.add(panelContenido, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);
    }

    private JPanel crearPanelEfectivo() {
        JPanel panel = crearPanelCampos();

        JLabel etiqueta = crearEtiqueta("Cantidad recibida");
        campoCantidadRecibida = crearCampo();

        panel.add(etiqueta);
        panel.add(Box.createVerticalStrut(7));
        panel.add(campoCantidadRecibida);

        return panel;
    }

    private JPanel crearPanelTarjeta() {
        JPanel panel = crearPanelCampos();

        JLabel etiqueta = crearEtiqueta("Número de tarjeta");
        campoNumeroTarjeta = crearCampo();

        panel.add(etiqueta);
        panel.add(Box.createVerticalStrut(7));
        panel.add(campoNumeroTarjeta);

        return panel;
    }

    private JPanel crearPanelTransferencia() {
        JPanel panel = crearPanelCampos();

        JLabel etiqueta = crearEtiqueta("Número de referencia");
        campoReferencia = crearCampo();

        panel.add(etiqueta);
        panel.add(Box.createVerticalStrut(7));
        panel.add(campoReferencia);

        return panel;
    }

    private JPanel crearPanelCampos() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        return panel;
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("Arial", Font.BOLD, 14));
        return etiqueta;
    }

    private JTextField crearCampo() {
        JTextField campo = new JTextField();
        campo.setFont(new Font("Arial", Font.PLAIN, 15));
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        return campo;
    }

    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 13));
        boton.setForeground(Color.BLACK);
        boton.setBackground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setPreferredSize(new Dimension(165, 38));
        return boton;
    }

    private void configurarEventos() {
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
        JOptionPane.showMessageDialog(
            this,
            mensaje,
            "Validación de pago",
            JOptionPane.WARNING_MESSAGE
        );
    }

    public void mostrarConfirmacion(String mensaje) {
        JOptionPane.showMessageDialog(
            this,
            mensaje,
            "Venta procesada",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
