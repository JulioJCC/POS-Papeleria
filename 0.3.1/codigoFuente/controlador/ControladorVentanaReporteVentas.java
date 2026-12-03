
package codigoFuente.controlador;

import codigoFuente.modelo.Reporte;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.servicio.ServicioReporte;
import codigoFuente.vista.VentanaReporteVentas;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

public class ControladorVentanaReporteVentas {
    private final GestorDatos gestorDatos;
    private final ServicioReporte servicioReporte;
    private final VentanaReporteVentas ventana;
    private final List<Reporte> reportes;

    public ControladorVentanaReporteVentas(GestorDatos gestorDatos) {
        this.gestorDatos = gestorDatos;
        this.servicioReporte = new ServicioReporte();
        this.ventana = new VentanaReporteVentas();

        this.reportes = servicioReporte.generarReportes(
            gestorDatos.obtenerTickets()
        );

        configurarEventos();
        cargarReportes();
        actualizarEstadisticas();

        ventana.setVisible(true);
    }

    private void configurarEventos() {
        ventana.establecerAccionVerReporte(this::abrirReporteIndividual);

        ventana.obtenerBotonMenuPrincipal().addActionListener(
            e -> regresarMenuPrincipal()
        );

        ventana.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                regresarMenuPrincipal();
            }
        });
    }

    private void cargarReportes() {
        Object[][] datos = new Object[reportes.size()][3];

        for (int i = 0; i < reportes.size(); i++) {
            Reporte reporte = reportes.get(i);

            datos[i][0] = reporte.obtenerIdReporte();
            datos[i][1] = reporte.obtenerFechaReporte();
            datos[i][2] = "Ver reporte";
        }

        ventana.mostrarReportes(datos);

        if (reportes.isEmpty()) {
            ventana.mostrarMensaje(
                "Todavía no existen ventas registradas para generar reportes."
            );
        }
    }

    private void actualizarEstadisticas() {
        int cantidadVentas = servicioReporte.calcularCantidadVentas(reportes);
        double dineroRecaudado =
            servicioReporte.calcularDineroRecaudado(reportes);

        ventana.actualizarEstadisticas(
            cantidadVentas,
            dineroRecaudado
        );
    }

    private void abrirReporteIndividual(int indice) {
        if (indice < 0 || indice >= reportes.size()) {
            return;
        }

        Reporte reporte = reportes.get(indice);

        new ControladorVentanaReporteIndividual(reporte);
    }

    private void regresarMenuPrincipal() {
        ventana.dispose();
        new codigoFuente.controlador.ControladorVentanaPrincipal(
            gestorDatos
        ).iniciar();
    }
}
