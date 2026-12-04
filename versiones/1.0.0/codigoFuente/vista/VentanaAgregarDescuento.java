package codigoFuente.vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

import codigoFuente.utilidades.ConfiguracionSistema;

public class VentanaAgregarDescuento extends JFrame {
    private JTextField campoBusqueda;
    private JLabel etiquetaNombre;
    private JLabel etiquetaIdentificador;
    private JLabel etiquetaDescripcion;
    private JLabel etiquetaPorcentaje;
    private JLabel etiquetaTipo;
    private JLabel etiquetaAplicacion;
    private JButton botonAgregar;
    private JButton botonCancelar;
    private JPopupMenu menuSugerencias;
    private JPanel panelSugerencias;
    private Consumer<String> accionSeleccionDescuento;

    public VentanaAgregarDescuento() {
        configurarVentana();
        inicializarComponentes();
    }

    public void configurarVentana() {
        setTitle("Añadir descuento - " + ConfiguracionSistema.NOMBRE_SISTEMA);
        setSize(650, 570);
        setMinimumSize(new Dimension(550, 500));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
    }

    public void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(20, 20));
        panelPrincipal.setBackground(ConfiguracionSistema.COLOR_FONDO);
        panelPrincipal.setBorder(new EmptyBorder(25, 30, 25, 30));
        JPanel panelEncabezado = new JPanel(new BorderLayout());
        panelEncabezado.setBackground(ConfiguracionSistema.COLOR_PRINCIPAL);
        panelEncabezado.setBorder(new EmptyBorder(12, 15, 12, 15));
        JLabel titulo = new JLabel("Añadir descuento");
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
        JLabel etiquetaBusqueda = crearEtiqueta("Buscar descuento");
        campoBusqueda = new JTextField();
        campoBusqueda.setFont(new Font("Arial", Font.PLAIN, 15));
        campoBusqueda.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        campoBusqueda.setBackground(Color.WHITE);
        campoBusqueda.setBorder(BorderFactory.createCompoundBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 1, true), new EmptyBorder(5, 8, 5, 8)));
        campoBusqueda.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        menuSugerencias = new JPopupMenu();
        panelSugerencias = new JPanel();
        panelSugerencias.setLayout(new BoxLayout(panelSugerencias, BoxLayout.Y_AXIS));
        panelSugerencias.setBackground(Color.WHITE);
        panelSugerencias.setBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 1));
        menuSugerencias.add(panelSugerencias);
        JPanel panelDatos = new JPanel();
        panelDatos.setLayout(new BoxLayout(panelDatos, BoxLayout.Y_AXIS));
        panelDatos.setBackground(Color.WHITE);
        panelDatos.setBorder(BorderFactory.createCompoundBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 2, true), new EmptyBorder(15, 15, 15, 15)));
        JLabel tituloDatos = new JLabel("Datos del descuento");
        tituloDatos.setFont(new Font("Arial", Font.BOLD, 17));
        tituloDatos.setForeground(ConfiguracionSistema.COLOR_PRINCIPAL);
        etiquetaNombre = crearDato("Nombre: ");
        etiquetaIdentificador = crearDato("Identificador: ");
        etiquetaDescripcion = crearDato("Descripción: ");
        etiquetaPorcentaje = crearDato("Porcentaje: ");
        etiquetaTipo = crearDato("Tipo: ");
        etiquetaAplicacion = crearDato("Aplicación: ");
        panelDatos.add(tituloDatos);
        panelDatos.add(Box.createVerticalStrut(12));
        panelDatos.add(etiquetaNombre);
        panelDatos.add(Box.createVerticalStrut(10));
        panelDatos.add(etiquetaIdentificador);
        panelDatos.add(Box.createVerticalStrut(10));
        panelDatos.add(etiquetaDescripcion);
        panelDatos.add(Box.createVerticalStrut(10));
        panelDatos.add(etiquetaPorcentaje);
        panelDatos.add(Box.createVerticalStrut(10));
        panelDatos.add(etiquetaTipo);
        panelDatos.add(Box.createVerticalStrut(10));
        panelDatos.add(etiquetaAplicacion);
        panelContenido.add(etiquetaBusqueda);
        panelContenido.add(Box.createVerticalStrut(7));
        panelContenido.add(campoBusqueda);
        panelContenido.add(Box.createVerticalStrut(20));
        panelContenido.add(panelDatos);
        botonAgregar = crearBoton("Agregar a la venta");
        botonCancelar = crearBoton("Cancelar");
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panelBotones.setBackground(ConfiguracionSistema.COLOR_FONDO);
        panelBotones.add(botonCancelar);
        panelBotones.add(botonAgregar);
        panelPrincipal.add(panelEncabezado, BorderLayout.NORTH);
        panelPrincipal.add(panelContenido, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        add(panelPrincipal);
        botonAgregar.setEnabled(false);
    }

    public JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("Arial", Font.BOLD, 14));
        etiqueta.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        return etiqueta;
    }

    public JLabel crearDato(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("Arial", Font.PLAIN, 14));
        etiqueta.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        return etiqueta;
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

    public void establecerAccionSeleccionDescuento(Consumer<String> accion) {
        accionSeleccionDescuento = accion;
    }

    public void mostrarSugerencias(List<String> sugerencias) {
        panelSugerencias.removeAll();
        if (sugerencias.isEmpty()) {
            menuSugerencias.setVisible(false);
            return;
        }
        for (String sugerencia : sugerencias) {
            JButton boton = new JButton(sugerencia);
            boton.setHorizontalAlignment(SwingConstants.LEFT);
            boton.setForeground(ConfiguracionSistema.COLOR_TEXTO);
            boton.setBackground(Color.WHITE);
            boton.setBorderPainted(false);
            boton.setFocusPainted(false);
            boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            boton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
            boton.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    boton.setBackground(ConfiguracionSistema.COLOR_3);
                }
                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    boton.setBackground(Color.WHITE);
                }
            });
            boton.addActionListener(e -> {
                menuSugerencias.setVisible(false);
                if (accionSeleccionDescuento != null) {
                    accionSeleccionDescuento.accept(sugerencia);
                }
            });
            panelSugerencias.add(boton);
        }
        panelSugerencias.revalidate();
        panelSugerencias.repaint();
        if (campoBusqueda.isShowing()) {
            menuSugerencias.show(campoBusqueda, 0, campoBusqueda.getHeight());
        }
    }

    public void mostrarDatosDescuento(String nombre, String identificador, String descripcion, double porcentaje, String tipo, String aplicacion) {
        etiquetaNombre.setText("Nombre: " + nombre);
        etiquetaIdentificador.setText("Identificador: " + identificador);
        etiquetaDescripcion.setText("Descripción: " + descripcion);
        etiquetaPorcentaje.setText(String.format("Porcentaje: %.2f%%", porcentaje));
        etiquetaTipo.setText("Tipo: " + tipo);
        etiquetaAplicacion.setText("Aplicación: " + aplicacion);
        botonAgregar.setEnabled(true);
    }

    public void limpiarDatosDescuento() {
        etiquetaNombre.setText("Nombre: ");
        etiquetaIdentificador.setText("Identificador: ");
        etiquetaDescripcion.setText("Descripción: ");
        etiquetaPorcentaje.setText("Porcentaje: ");
        etiquetaTipo.setText("Tipo: ");
        etiquetaAplicacion.setText("Aplicación: ");
        botonAgregar.setEnabled(false);
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Validación", JOptionPane.WARNING_MESSAGE);
    }

    public void establecerDescuentoConfirmado(boolean confirmado) {
        botonAgregar.setEnabled(confirmado);
    }

    public JTextField obtenerCampoBusqueda() {
        return campoBusqueda;
    }

    public JButton obtenerBotonAgregar() {
        return botonAgregar;
    }

    public JButton obtenerBotonCancelar() {
        return botonCancelar;
    }
}