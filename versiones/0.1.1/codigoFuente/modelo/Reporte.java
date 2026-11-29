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
        if (ticket != null && ticket.obtenerFechaVenta().equals(fechaReporte)) {
            tickets.add(ticket);
        }
    }
}