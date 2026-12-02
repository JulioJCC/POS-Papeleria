
package codigoFuente.modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.modelo.descuento.DescuentoArticulo;
import codigoFuente.modelo.descuento.DescuentoCategoria;
import codigoFuente.modelo.descuento.DescuentoVenta;
import codigoFuente.modelo.pago.Pago;
import codigoFuente.modelo.pago.PagoEfectivo;
import codigoFuente.modelo.pago.PagoTarjeta;
import codigoFuente.modelo.pago.PagoTransferencia;

public class Ticket {
    //Atributos
    private String idVenta;
    private String fechaVenta;
    private List<DetalleVenta> detallesVenta;
    private List<Descuento> descuentos;
    private Pago pago;
    //Constructor para generar un ticket nuevo
    public Ticket(Venta venta) {
        if (venta == null || !venta.estaPagada()) {
            throw new IllegalArgumentException("No se puede generar un ticket sin una venta pagada.");
        }
        this.idVenta = venta.obtenerIdVenta();
        this.fechaVenta = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yy - HH:mm:ss"));
        this.detallesVenta = new ArrayList<>();
        this.descuentos = new ArrayList<>();
        for (DetalleVenta detalle : venta.obtenerDetallesVenta()) {
            this.detallesVenta.add(copiarDetalle(detalle));
        }
        for (Descuento descuento : venta.obtenerDescuentos()) {
            this.descuentos.add(copiarDescuento(descuento));
        }
        this.pago = copiarPago(venta.obtenerPago());
    }
    //Constructor para recuperar un ticket desde JSON
    public Ticket(String idVenta, String fechaVenta, List<DetalleVenta> detallesVenta, List<Descuento> descuentos, Pago pago) {
        if (idVenta == null || idVenta.trim().isEmpty()) {
            throw new IllegalArgumentException("El id de venta no puede estar vacío.");
        }
        if (fechaVenta == null || fechaVenta.trim().isEmpty()) {
            throw new IllegalArgumentException("La fecha de venta no puede estar vacía.");
        }
        if (detallesVenta == null || descuentos == null || pago == null) {
            throw new IllegalArgumentException("Los datos del ticket no pueden ser nulos.");
        }
        this.idVenta = idVenta.trim();
        this.fechaVenta = fechaVenta.trim();
        this.detallesVenta = new ArrayList<>();
        this.descuentos = new ArrayList<>();
        for (DetalleVenta detalle : detallesVenta) {
            this.detallesVenta.add(copiarDetalle(detalle));
        }
        for (Descuento descuento : descuentos) {
            this.descuentos.add(copiarDescuento(descuento));
        }
        this.pago = copiarPago(pago);
    }
    //métodos de acceso
    public String obtenerIdVenta() {
        return idVenta;
    }
    public String obtenerFechaVenta() {
        return fechaVenta;
    }
    public List<DetalleVenta> obtenerDetallesVenta() {
        List<DetalleVenta> copia = new ArrayList<>();
        for (DetalleVenta detalle : detallesVenta) {
            copia.add(copiarDetalle(detalle));
        }
        return List.copyOf(copia);
    }
    public List<Descuento> obtenerDescuentos() {
        List<Descuento> copia = new ArrayList<>();
        for (Descuento descuento : descuentos) {
            copia.add(copiarDescuento(descuento));
        }
        return List.copyOf(copia);
    }
    public Pago obtenerPago() {
        return copiarPago(pago);
    }
    //métodos de operación
    public double calcularSubtotalVenta() {
        double subtotal = 0;
        for (DetalleVenta detalle : detallesVenta) {
            subtotal += detalle.obtenerSubtotal();
        }
        return subtotal;
    }
    public double calcularTotalPagado() {
        return pago.obtenerImporte();
    }
    //métodos de clase
    private DetalleVenta copiarDetalle(DetalleVenta detalle) {
        if (detalle == null) {
            throw new IllegalArgumentException("El detalle de venta no puede ser nulo.");
        }
        return new DetalleVenta(detalle.obtenerIdDetalleVenta(), detalle.obtenerIdArticulo(), detalle.obtenerNombreArticulo(), detalle.obtenerCantidad(), detalle.obtenerPrecioUnitario());
    }
    private Descuento copiarDescuento(Descuento descuento) {
        if (descuento instanceof DescuentoArticulo) {
            DescuentoArticulo descuentoArticulo = (DescuentoArticulo) descuento;
            return new DescuentoArticulo(descuento.obtenerIdDescuento(), descuento.obtenerNombreDescuento(), descuento.obtenerDescripcionDescuento(), descuento.obtenerPorcentajeDescuento(), descuento.obtenerEstaActivoDescuento(), descuentoArticulo.obtenerIdArticulo());
        }
        if (descuento instanceof DescuentoCategoria) {
            DescuentoCategoria descuentoCategoria = (DescuentoCategoria) descuento;
            return new DescuentoCategoria(descuento.obtenerIdDescuento(), descuento.obtenerNombreDescuento(),  descuento.obtenerDescripcionDescuento(), descuento.obtenerPorcentajeDescuento(), descuento.obtenerEstaActivoDescuento(), descuentoCategoria.obtenerIdCategoria());
        }
        if (descuento instanceof DescuentoVenta) {
            return new DescuentoVenta(descuento.obtenerIdDescuento(), descuento.obtenerNombreDescuento(), descuento.obtenerDescripcionDescuento(), descuento.obtenerPorcentajeDescuento(), descuento.obtenerEstaActivoDescuento());
        }
        throw new IllegalArgumentException("Tipo de descuento no compatible.");
    }
    private Pago copiarPago(Pago pago) {
        if (pago instanceof PagoEfectivo) {
            PagoEfectivo pagoEfectivo = (PagoEfectivo) pago;
            return new PagoEfectivo(pago.obtenerIdPago(), pago.obtenerImporte(), pagoEfectivo.obtenerCantidadRecibida(), pagoEfectivo.obtenerCambio());
        }
        if (pago instanceof PagoTarjeta) {
            PagoTarjeta pagoTarjeta = (PagoTarjeta) pago;
            return new PagoTarjeta( pago.obtenerIdPago(), pago.obtenerImporte(), pagoTarjeta.obtenerNumeroDeTarjeta());
        }
        if (pago instanceof PagoTransferencia) {
            PagoTransferencia pagoTransferencia = (PagoTransferencia) pago;
            return new PagoTransferencia(pago.obtenerIdPago(), pago.obtenerImporte(), pagoTransferencia.obtenerNumeroReferencia());
        }
        throw new IllegalArgumentException("Tipo de pago no compatible.");
    }
}
