package codigoFuente.modelo;

import java.util.ArrayList;
import java.util.List;

import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.modelo.pago.Pago;

public class Venta {
    //Atributos
    private String idVenta;
    private List<DetalleVenta> detallesVenta;
    private List<Descuento> descuentos;
    private Pago pago;
    //Constructor
    public Venta(String idVenta) {
        establecerIdVenta(idVenta);
        this.detallesVenta = new ArrayList<>();
        this.descuentos = new ArrayList<>();
        this.pago = null;
    }
    //métodos de acceso
    public String obtenerIdVenta() {
        return idVenta;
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
    //métodos de operación
    public boolean eliminarDetalle(String idDetalleVenta) {
        if (idDetalleVenta == null || idDetalleVenta.trim().isEmpty()) {
            return false;
        }
        return detallesVenta.removeIf(detalle -> detalle.obtenerIdDetalleVenta().equals(idDetalleVenta.trim()));
    }
    public boolean eliminarDescuento(String idDescuento) {
        if (idDescuento == null || idDescuento.trim().isEmpty()) {
            return false;
        }
        return descuentos.removeIf(descuento -> descuento.obtenerIdDescuento().equals(idDescuento.trim()));
    }
    public double calcularSubtotalVenta() {
        double subtotal = 0;
        for (DetalleVenta detalle : detallesVenta) {
            subtotal += detalle.obtenerSubtotal();
        }
        return subtotal;
    }
    public boolean estaPagada() {
        return pago != null;
    }
}