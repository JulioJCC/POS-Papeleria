
package codigoFuente.servicio;

import codigoFuente.modelo.Reporte;
import codigoFuente.modelo.Ticket;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class ServicioReporte {
    private static final DateTimeFormatter FORMATO_FECHA =
        DateTimeFormatter.ofPattern("dd/MM/yy");

    public List<Reporte> generarReportes(List<Ticket> tickets) {
        Map<LocalDate, Reporte> reportesPorFecha =
            new TreeMap<>((fecha1, fecha2) -> fecha2.compareTo(fecha1));

        if (tickets == null) {
            return new ArrayList<>();
        }

        for (Ticket ticket : tickets) {
            if (ticket == null || ticket.obtenerFechaVenta() == null) {
                continue;
            }

            String fechaTexto = obtenerFecha(ticket);

            if (fechaTexto == null) {
                continue;
            }

            try {
                LocalDate fecha = LocalDate.parse(fechaTexto, FORMATO_FECHA);

                Reporte reporte = reportesPorFecha.get(fecha);

                if (reporte == null) {
                    String identificador = "REP-" +
                        fecha.format(DateTimeFormatter.ofPattern("ddMMyy"));

                    reporte = new Reporte(identificador, fechaTexto);
                    reportesPorFecha.put(fecha, reporte);
                }

                reporte.agregarTicket(ticket);

            } catch (DateTimeParseException e) {
                // Se omiten tickets cuya fecha no tenga el formato esperado.
            }
        }

        return new ArrayList<>(reportesPorFecha.values());
    }

    private String obtenerFecha(Ticket ticket) {
        String fechaVenta = ticket.obtenerFechaVenta();

        if (fechaVenta.length() < 8) {
            return null;
        }

        return fechaVenta.substring(0, 8);
    }

    public int calcularCantidadVentas(List<Reporte> reportes) {
        int cantidad = 0;

        if (reportes != null) {
            for (Reporte reporte : reportes) {
                cantidad += reporte.calcularCantidadVentas();
            }
        }

        return cantidad;
    }

    public double calcularDineroRecaudado(List<Reporte> reportes) {
        double total = 0;

        if (reportes != null) {
            for (Reporte reporte : reportes) {
                total += reporte.calcularTotalVentas();
            }
        }

        return Math.round(total * 100.0) / 100.0;
    }
}
