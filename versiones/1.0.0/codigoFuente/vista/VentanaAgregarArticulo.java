package codigoFuente.vista;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.function.Consumer;

import codigoFuente.modelo.articulo.Articulo;
import codigoFuente.utilidades.ConfiguracionSistema;

public class VentanaAgregarArticulo extends JFrame {
    private JTextField campoBusqueda;
    private JTextField campoCantidad;
    private JLabel etiquetaNombre;
    private JLabel etiquetaIdentificador;
    private JLabel etiquetaDescripcion;
    private JLabel etiquetaPrecio;
    private JLabel etiquetaTipo;
    private JLabel etiquetaDisponibilidad;
    private JLabel etiquetaSubtotal;
    private JButton botonConfirmarCantidad;
    private JButton botonAgregar;
    private JButton botonCancelar;
    private JPopupMenu menuSugerencias;
    private JPanel panelSugerencias;
    private Consumer<String> accionSeleccionArticulo;

    public VentanaAgregarArticulo() {
        configurarVentana();
        inicializarComponentes();
    }

    public void configurarVentana() {
        setTitle(ConfiguracionSistema.NOMBRE_SISTEMA);
        setSize(650, 650);
        setMinimumSize(new Dimension(550, 550));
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
        panelEncabezado.setBorder(new EmptyBorder(15, 20, 15, 20));
        JLabel titulo = new JLabel("Añadir artículo");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        titulo.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);
        JLabel nombreSistema = new JLabel(ConfiguracionSistema.NOMBRE_SISTEMA);
        nombreSistema.setFont(new Font("SansSerif", Font.BOLD, 15));
        nombreSistema.setForeground(ConfiguracionSistema.COLOR_TEXTO_CLARO);
        panelEncabezado.add(titulo, BorderLayout.WEST);
        panelEncabezado.add(nombreSistema, BorderLayout.EAST);
        JPanel panelContenido = new JPanel();
        panelContenido.setLayout(new BoxLayout(panelContenido, BoxLayout.Y_AXIS));
        panelContenido.setBackground(ConfiguracionSistema.COLOR_FONDO);
        JLabel etiquetaBusqueda = crearEtiqueta("Buscar producto o servicio");
        campoBusqueda = new JTextField();
        campoBusqueda.setFont(new Font("SansSerif", Font.PLAIN, 15));
        campoBusqueda.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        campoBusqueda.setBorder(new CompoundBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 1, true), new EmptyBorder(5, 8, 5, 8)));
        menuSugerencias = new JPopupMenu();
        panelSugerencias = new JPanel();
        panelSugerencias.setLayout(new BoxLayout(panelSugerencias, BoxLayout.Y_AXIS));
        panelSugerencias.setBackground(Color.WHITE);
        menuSugerencias.setBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 1, true));
        menuSugerencias.add(panelSugerencias);
        JPanel panelDatos = new JPanel();
        panelDatos.setLayout(new BoxLayout(panelDatos, BoxLayout.Y_AXIS));
        panelDatos.setBackground(Color.WHITE);
        panelDatos.setBorder(new CompoundBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 2, true), new EmptyBorder(15, 15, 15, 15)));
        JLabel tituloDatos = new JLabel("Datos del artículo");
        tituloDatos.setFont(new Font("SansSerif", Font.BOLD, 17));
        tituloDatos.setForeground(ConfiguracionSistema.COLOR_9);
        etiquetaNombre = crearDato("Nombre: ");
        etiquetaIdentificador = crearDato("Identificador: ");
        etiquetaDescripcion = crearDato("Descripción: ");
        etiquetaPrecio = crearDato("Precio: ");
        etiquetaTipo = crearDato("Tipo: ");
        etiquetaDisponibilidad = crearDato("Disponibilidad: ");
        panelDatos.add(tituloDatos);
        panelDatos.add(Box.createVerticalStrut(12));
        panelDatos.add(etiquetaNombre);
        panelDatos.add(Box.createVerticalStrut(8));
        panelDatos.add(etiquetaIdentificador);
        panelDatos.add(Box.createVerticalStrut(8));
        panelDatos.add(etiquetaDescripcion);
        panelDatos.add(Box.createVerticalStrut(8));
        panelDatos.add(etiquetaPrecio);
        panelDatos.add(Box.createVerticalStrut(8));
        panelDatos.add(etiquetaTipo);
        panelDatos.add(Box.createVerticalStrut(8));
        panelDatos.add(etiquetaDisponibilidad);
        JLabel etiquetaCantidad = crearEtiqueta("Cantidad");
        campoCantidad = new JTextField();
        campoCantidad.setFont(new Font("SansSerif", Font.PLAIN, 15));
        campoCantidad.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        campoCantidad.setBorder(new CompoundBorder(new LineBorder(ConfiguracionSistema.COLOR_9, 1, true), new EmptyBorder(5, 8, 5, 8)));
        botonConfirmarCantidad = crearBoton("Confirmar cantidad");
        botonAgregar = crearBoton("Agregar a la venta");
        botonCancelar = crearBoton("Cancelar");
        etiquetaSubtotal = new JLabel("Subtotal: $0.00");
        etiquetaSubtotal.setFont(new Font("SansSerif", Font.BOLD, 17));
        etiquetaSubtotal.setForeground(ConfiguracionSistema.COLOR_9);
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panelBotones.setBackground(ConfiguracionSistema.COLOR_FONDO);
        panelBotones.add(botonCancelar);
        panelBotones.add(botonAgregar);
        panelContenido.add(etiquetaBusqueda);
        panelContenido.add(Box.createVerticalStrut(7));
        panelContenido.add(campoBusqueda);
        panelContenido.add(Box.createVerticalStrut(20));
        panelContenido.add(panelDatos);
        panelContenido.add(Box.createVerticalStrut(20));
        panelContenido.add(etiquetaCantidad);
        panelContenido.add(Box.createVerticalStrut(7));
        panelContenido.add(campoCantidad);
        panelContenido.add(Box.createVerticalStrut(10));
        panelContenido.add(botonConfirmarCantidad);
        panelContenido.add(Box.createVerticalStrut(15));
        panelContenido.add(etiquetaSubtotal);
        panelPrincipal.add(panelEncabezado, BorderLayout.NORTH);
        panelPrincipal.add(panelContenido, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        add(panelPrincipal);
        botonAgregar.setEnabled(false);
    }

    public JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 14));
        etiqueta.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        return etiqueta;
    }

    public JLabel crearDato(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("SansSerif", Font.PLAIN, 14));
        etiqueta.setForeground(ConfiguracionSistema.COLOR_TEXTO);
        return etiqueta;
    }

    public JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.BOLD, 13));
        boton.setForeground(ConfiguracionSistema.COLOR_10);
        boton.setBackground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(new LineBorder(ConfiguracionSistema.COLOR_10, 2, true));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setPreferredSize(new Dimension(165, 38));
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

    public void establecerAccionSeleccionArticulo(Consumer<String> accion) {
        accionSeleccionArticulo = accion;
    }

    public void mostrarSugerencias(List<String> sugerencias) {
        panelSugerencias.removeAll();
        if (sugerencias.isEmpty()) {
            menuSugerencias.setVisible(false);
            return;
        }
        for (String sugerencia : sugerencias) {
            JButton boton = new JButton(sugerencia);
            boton.setFont(new Font("SansSerif", Font.PLAIN, 14));
            boton.setForeground(ConfiguracionSistema.COLOR_TEXTO);
            boton.setHorizontalAlignment(SwingConstants.LEFT);
            boton.setBackground(Color.WHITE);
            boton.setBorderPainted(false);
            boton.setFocusPainted(false);
            boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            boton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
            boton.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    boton.setBackground(ConfiguracionSistema.COLOR_3);
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    boton.setBackground(Color.WHITE);
                }
            });
            boton.addActionListener(e -> {
                menuSugerencias.setVisible(false);
                if (accionSeleccionArticulo != null) {
                    accionSeleccionArticulo.accept(sugerencia);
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

    public void mostrarDatosArticulo(Articulo articulo, String identificador, String tipo, String disponibilidad) {
        etiquetaNombre.setText("Nombre: " + articulo.obtenerNombreArticulo());
        etiquetaIdentificador.setText("Identificador: " + identificador);
        etiquetaDescripcion.setText("Descripción: " + articulo.obtenerDescripcionArticulo());
        etiquetaPrecio.setText(String.format("Precio: $%.2f", articulo.obtenerPrecioArticulo()));
        etiquetaTipo.setText("Tipo: " + tipo);
        etiquetaDisponibilidad.setText("Disponibilidad: " + disponibilidad);
        campoCantidad.setText("");
        etiquetaSubtotal.setText("Subtotal: $0.00");
        botonAgregar.setEnabled(false);
    }

    public void actualizarSubtotal(double subtotal) {
        etiquetaSubtotal.setText(String.format("Subtotal: $%.2f", subtotal));
    }

    public void limpiarDatosArticulo() {
        etiquetaNombre.setText("Nombre: ");
        etiquetaIdentificador.setText("Identificador: ");
        etiquetaDescripcion.setText("Descripción: ");
        etiquetaPrecio.setText("Precio: ");
        etiquetaTipo.setText("Tipo: ");
        etiquetaDisponibilidad.setText("Disponibilidad: ");
        campoCantidad.setText("");
        etiquetaSubtotal.setText("Subtotal: $0.00");
        botonAgregar.setEnabled(false);
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Validación", JOptionPane.WARNING_MESSAGE);
    }

    public void establecerCantidadConfirmada(boolean confirmada) {
        botonAgregar.setEnabled(confirmada);
    }

    public JTextField obtenerCampoBusqueda() {
        return campoBusqueda;
    }

    public JTextField obtenerCampoCantidad() {
        return campoCantidad;
    }

    public JButton obtenerBotonConfirmarCantidad() {
        return botonConfirmarCantidad;
    }

    public JButton obtenerBotonAgregar() {
        return botonAgregar;
    }

    public JButton obtenerBotonCancelar() {
        return botonCancelar;
    }
}