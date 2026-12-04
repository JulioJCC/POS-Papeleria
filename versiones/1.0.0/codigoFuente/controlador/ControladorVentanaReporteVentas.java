package codigoFuente.controlador;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

import codigoFuente.excepcion.ExcepcionReporte;
import codigoFuente.modelo.Reporte;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.servicio.ServicioReporte;
import codigoFuente.vista.VentanaReporteVentas;

public class ControladorVentanaReporteVentas {
    private final GestorDatos gestorDatos;
    private final ServicioReporte servicioReporte;
    private final VentanaReporteVentas ventana;
    private final List<Reporte> reportes;
    public ControladorVentanaReporteVentas(GestorDatos gestorDatos) {
        this.gestorDatos = gestorDatos;
        this.servicioReporte = new ServicioReporte();
        this.ventana = new VentanaReporteVentas();
        List<Reporte> reportesGenerados;
        try {
            reportesGenerados = servicioReporte.generarReportes(gestorDatos.obtenerTickets());
        } catch (ExcepcionReporte e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error en reportes", JOptionPane.ERROR_MESSAGE);
            reportesGenerados = new ArrayList<>();
        }
        this.reportes = reportesGenerados;
        configurarEventos();
        cargarReportes();
        actualizarEstadisticas();
        ventana.setVisible(true);
    }
    public void configurarEventos() {
        ventana.establecerAccionVerReporte(this::abrirReporteIndividual);
        ventana.obtenerBotonMenuPrincipal().addActionListener(e -> regresarMenuPrincipal());
        ventana.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                regresarMenuPrincipal();
            }
        });
    }
    public void cargarReportes() {
        Object[][] datos = new Object[reportes.size()][3];
        for (int i = 0; i < reportes.size(); i++) {
            Reporte reporte = reportes.get(i);
            datos[i][0] = reporte.obtenerIdReporte();
            datos[i][1] = reporte.obtenerFechaReporte();
            datos[i][2] = "Ver reporte";
        }
        ventana.mostrarReportes(datos);
        if (reportes.isEmpty()) {
            ventana.mostrarMensaje("Todavía no existen ventas registradas para generar reportes.");
        }
    }
    public void actualizarEstadisticas() {
        int cantidadVentas = servicioReporte.calcularCantidadVentas(reportes);
        double dineroRecaudado =
            servicioReporte.calcularDineroRecaudado(reportes);
        ventana.actualizarEstadisticas(cantidadVentas, dineroRecaudado);
    }
    public void abrirReporteIndividual(int indice) {
        if (indice < 0 || indice >= reportes.size()) {
            return;
        }
        Reporte reporte = reportes.get(indice);
        new ControladorVentanaReporteIndividual(reporte);
    }
    public void regresarMenuPrincipal() {
        ventana.dispose();
        new codigoFuente.controlador.ControladorVentanaPrincipal(gestorDatos).iniciar();
    }
}
