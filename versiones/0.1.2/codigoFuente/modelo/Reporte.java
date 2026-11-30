package codigoFuente.modelo;

import java.util.ArrayList;
import java.util.List;

public class Reporte {
    //Atributos
    private String idReporte;
    private String fechaReporte;
    private List<Ticket> tickets;
    //Constructor
    public Reporte(String idReporte, String fechaReporte) {
        establecerIdReporte(idReporte);
        establecerFechaReporte(fechaReporte);
        this.tickets = new ArrayList<>();
    }
    //métodos de acceso
    public String obtenerIdReporte() {
        return idReporte;
    }
    public String obtenerFechaReporte() {
        return fechaReporte;
    }
    public List<Ticket> obtenerTickets() {
        return List.copyOf(tickets);
    }
    //métodos de asignación
    public void establecerIdReporte(String idReporte) {
        this.idReporte = (idReporte != null && !idReporte.trim().isEmpty()) ? idReporte.trim() : "Sin id";
    }
    public void establecerFechaReporte(String fechaReporte) {
        this.fechaReporte = (fechaReporte != null && !fechaReporte.trim().isEmpty()) ? fechaReporte.trim() : "Sin fecha";
    }
    public void agregarTicket(Ticket ticket) {
        if (ticket != null && ticket.obtenerFechaVenta().substring(0, 8).equals(fechaReporte)) {
            tickets.add(ticket);
        }
    }
    //métodos de operación
    public boolean eliminarTicket(String idVenta) {
        if (idVenta == null || idVenta.trim().isEmpty()) {
            return false;
        }
        return tickets.removeIf(ticket -> ticket.obtenerIdVenta().equals(idVenta.trim()));
    }
    public int calcularCantidadVentas() {
        return tickets.size();
    }
    public double calcularTotalVentas() {
        double total = 0;
        for (Ticket ticket : tickets) {
            total += ticket.calcularTotalPagado();
        }
        return total;
    }
    public double calcularPromedioVenta() {
        return (tickets.isEmpty()) ? 0 : calcularTotalVentas() / tickets.size();
    }
}