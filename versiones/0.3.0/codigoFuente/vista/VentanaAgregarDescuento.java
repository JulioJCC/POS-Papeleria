
package codigoFuente.vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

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

    private void configurarVentana() {
        setTitle("Añadir descuento - POS - Papelería");
        setSize(650, 570);
        setMinimumSize(new Dimension(550, 500));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
    }

    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(20, 20));
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setBorder(new EmptyBorder(25, 30, 25, 30));

        JPanel panelEncabezado = new JPanel(new BorderLayout());
        panelEncabezado.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("Añadir descuento");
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

        JLabel etiquetaBusqueda = crearEtiqueta("Buscar descuento");

        campoBusqueda = new JTextField();
        campoBusqueda.setFont(new Font("Arial", Font.PLAIN, 15));
        campoBusqueda.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 38)
        );

        menuSugerencias = new JPopupMenu();
        panelSugerencias = new JPanel();
        panelSugerencias.setLayout(
            new BoxLayout(panelSugerencias, BoxLayout.Y_AXIS)
        );
        panelSugerencias.setBackground(Color.WHITE);
        menuSugerencias.add(panelSugerencias);

        JPanel panelDatos = new JPanel();
        panelDatos.setLayout(new BoxLayout(panelDatos, BoxLayout.Y_AXIS));
        panelDatos.setBackground(Color.WHITE);
        panelDatos.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                new EmptyBorder(15, 15, 15, 15)
            )
        );

        JLabel tituloDatos = new JLabel("Datos del descuento");
        tituloDatos.setFont(new Font("Arial", Font.BOLD, 17));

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

        JPanel panelBotones = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );
        panelBotones.setBackground(Color.WHITE);
        panelBotones.add(botonCancelar);
        panelBotones.add(botonAgregar);

        panelPrincipal.add(panelEncabezado, BorderLayout.NORTH);
        panelPrincipal.add(panelContenido, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);
        botonAgregar.setEnabled(false);
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("Arial", Font.BOLD, 14));
        return etiqueta;
    }

    private JLabel crearDato(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("Arial", Font.PLAIN, 14));
        return etiqueta;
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

    public void establecerAccionSeleccionDescuento(
        Consumer<String> accion
    ) {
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
            boton.setBackground(Color.WHITE);
            boton.setBorderPainted(false);
            boton.setFocusPainted(false);
            boton.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 32)
            );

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
            menuSugerencias.show(
                campoBusqueda,
                0,
                campoBusqueda.getHeight()
            );
        }
    }


    public void mostrarDatosDescuento(
        String nombre,
        String identificador,
        String descripcion,
        double porcentaje,
        String tipo,
        String aplicacion
    ) {
        etiquetaNombre.setText("Nombre: " + nombre);
        etiquetaIdentificador.setText("Identificador: " + identificador);
        etiquetaDescripcion.setText("Descripción: " + descripcion);
        etiquetaPorcentaje.setText(
            String.format("Porcentaje: %.2f%%", porcentaje)
        );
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
        JOptionPane.showMessageDialog(
            this,
            mensaje,
            "Validación",
            JOptionPane.WARNING_MESSAGE
        );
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
