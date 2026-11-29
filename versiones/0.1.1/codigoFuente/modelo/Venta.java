package codigoFuente.modelo;

import java.util.ArrayList;
import java.util.List;

import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.modelo.pago.Pago;

public class Venta {
    //Atributos
    private String idVenta;
    private String fechaVenta;
    private List<DetalleVenta> detallesVenta;
    private List<Descuento> descuentos;
    private Pago pago;
    //Constructor
    public Venta(String idVenta, String fechaVenta) {
        establecerIdVenta(idVenta);
        establecerFechaVenta(fechaVenta);
        this.detallesVenta = new ArrayList<>();
        this.descuentos = new ArrayList<>();
        this.pago = null;
    }
    //métodos de acceso
    public String obtenerIdVenta() {
        return idVenta;
    }
    public String obtenerFechaVenta() {
        return fechaVenta;
    }
    public List<DetalleVenta> obtenerDetallesVenta() {
        return List.copyOf(detallesVenta);
    }
    public List<Descuento> obtenerDescuentos() {
        return List.copyOf(descuentos);
    }
    public Pago obtenerPago() {
        return pago;
    }
    //métodos de asignación
    public void establecerIdVenta(String idVenta) {
        this.idVenta = (idVenta != null && !idVenta.trim().isEmpty()) ? idVenta.trim() : "Sin id";
    }
    public void establecerFechaVenta(String fechaVenta) {
        this.fechaVenta = (fechaVenta != null && !fechaVenta.trim().isEmpty()) ? fechaVenta.trim() : "Sin fecha";
    }
    public void agregarDetalle(DetalleVenta detalle) {
        if (detalle != null) {
            detallesVenta.add(detalle);
        }
    }
    public void agregarDescuento(Descuento descuento) {
        if (descuento != null) {
            descuentos.add(descuento);
        }
    }
    public void asignarPago(Pago pago) {
        this.pago = pago;
    }
}