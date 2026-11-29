package codigoFuente.modelo;

import java.util.ArrayList;
import java.util.List;

import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.modelo.pago.Pago;

public class Venta {
    private String idVenta;
    private String fechaVenta;
    private List<DetalleVenta> detallesVenta;
    private List<Descuento> descuentos;
    private Pago pago;

    public Venta(String idVenta, String fechaVenta) {
        this.idVenta = idVenta;
        this.fechaVenta = fechaVenta;
        this.detallesVenta = new ArrayList<>();
        this.descuentos = new ArrayList<>();
    }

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

    public void agregarDetalle(DetalleVenta detalle) {
        detallesVenta.add(detalle);
    }
    public void agregarDescuento(Descuento descuento) {
        descuentos.add(descuento);
    }
    public void asignarPago(Pago pago) {
        this.pago = pago;
    }
}
