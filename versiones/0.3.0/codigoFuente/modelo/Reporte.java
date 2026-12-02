
package codigoFuente.modelo;

import java.util.ArrayList;
import java.util.List;

public class Reporte {
    private String idReporte;
    private String fechaReporte;
    private List<Ticket> tickets;

    public Reporte(String idReporte, String fechaReporte) {
        establecerIdReporte(idReporte);
        establecerFechaReporte(fechaReporte);
        this.tickets = new ArrayList<>();
    }

    public String obtenerIdReporte() {
        return idReporte;
    }

    public String obtenerFechaReporte() {
        return fechaReporte;
    }

    public List<Ticket> obtenerTickets() {
        return List.copyOf(tickets);
    }

    public void establecerIdReporte(String idReporte) {
        this.idReporte = (idReporte != null && !idReporte.trim().isEmpty())
            ? idReporte.trim() : "Sin id";
    }

    public void establecerFechaReporte(String fechaReporte) {
        this.fechaReporte = (fechaReporte != null && !fechaReporte.trim().isEmpty())
            ? fechaReporte.trim() : "Sin fecha";
    }

    public void agregarTicket(Ticket ticket) {
        if (ticket == null) {
            return;
        }

        String fechaTicket = ticket.obtenerFechaVenta();

        if (fechaTicket == null || fechaTicket.length() < 8) {
            return;
        }

        String diaTicket = fechaTicket.substring(0, 8);

        if (diaTicket.equals(fechaReporte)) {
            boolean yaExiste = tickets.stream().anyMatch(
                existente -> existente.obtenerIdVenta().equals(ticket.obtenerIdVenta())
            );

            if (!yaExiste) {
                tickets.add(ticket);
            }
        }
    }

    public int calcularCantidadVentas() {
        return tickets.size();
    }

    public double calcularTotalVentas() {
        double total = 0;

        for (Ticket ticket : tickets) {
            total += ticket.calcularTotalPagado();
        }

        return Math.round(total * 100.0) / 100.0;
    }

    public double calcularPromedioVenta() {
        return tickets.isEmpty()
            ? 0
            : Math.round((calcularTotalVentas() / tickets.size()) * 100.0) / 100.0;
    }
}
