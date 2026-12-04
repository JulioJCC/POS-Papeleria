package codigoFuente.servicio;

import codigoFuente.modelo.Reporte;
import codigoFuente.modelo.Ticket;
import codigoFuente.excepcion.ExcepcionReporte;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class ServicioReporte {
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yy");

    public List<Reporte> generarReportes(List<Ticket> tickets) throws ExcepcionReporte {
        if (tickets == null) {
            throw new ExcepcionReporte("No se pueden generar reportes: la lista de tickets es nula.");
        }
        Map<LocalDate, Reporte> reportesPorFecha = new TreeMap<>((fecha1, fecha2) -> fecha2.compareTo(fecha1));
        for (Ticket ticket : tickets) {
            if (ticket == null) {
                continue;
            }
            if (ticket.obtenerFechaVenta() == null) {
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
                    String identificador = "REP-" + fecha.format(DateTimeFormatter.ofPattern("ddMMyy"));
                    reporte = new Reporte(identificador, fechaTexto);
                    reportesPorFecha.put(fecha, reporte);
                }
                reporte.agregarTicket(ticket);
            } catch (DateTimeParseException e) {
                throw new ExcepcionReporte("No se pudo generar el reporte. La fecha '" + fechaTexto + "' tiene un formato inválido.", e);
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
                if (reporte != null) {
                    cantidad += reporte.calcularCantidadVentas();
                }
            }
        }
        return cantidad;
    }

    public double calcularDineroRecaudado(List<Reporte> reportes) {
        double total = 0;
        if (reportes != null) {
            for (Reporte reporte : reportes) {
                if (reporte != null) {
                    total += reporte.calcularTotalVentas();
                }
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }
}