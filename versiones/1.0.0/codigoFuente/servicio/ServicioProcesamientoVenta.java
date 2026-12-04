package codigoFuente.servicio;

import java.util.Map;

import codigoFuente.modelo.Ticket;
import codigoFuente.modelo.Venta;
import codigoFuente.modelo.pago.Pago;
import codigoFuente.modelo.pago.PagoEfectivo;
import codigoFuente.excepcion.ExcepcionProcesamientoVenta;
import codigoFuente.excepcion.ExcepcionTicket;

public class ServicioProcesamientoVenta {
    // Atributos
    private ServicioVenta servicioVenta;
    private ServicioInventario servicioInventario;
    private Map<String, String> categoriasPorArticulo;
    // Constructor
    public ServicioProcesamientoVenta(ServicioVenta servicioVenta, ServicioInventario servicioInventario, Map<String, String> categoriasPorArticulo) {
        this.servicioVenta = servicioVenta;
        this.servicioInventario = servicioInventario;
        this.categoriasPorArticulo = categoriasPorArticulo;
    }
    // Métodos de operación
    public Ticket procesarVenta(Venta venta, Pago pago) throws ExcepcionProcesamientoVenta {
        // Validar los datos iniciales
        if (venta == null) {
            throw new ExcepcionProcesamientoVenta("La venta no existe.");
        }
        if (pago == null) {
            throw new ExcepcionProcesamientoVenta("La venta necesita un pago.");
        }
        if (venta.estaPagada()) {
            throw new ExcepcionProcesamientoVenta("La venta ya tiene un pago registrado.");
        }
        if (venta.obtenerDetallesVenta().isEmpty()) {
            throw new ExcepcionProcesamientoVenta("No se puede procesar una venta sin artículos.");
        }
        // Verificar existencias antes de modificar el inventario
        if (!servicioInventario.verificarExistencias(venta)) {
            throw new ExcepcionProcesamientoVenta(servicioInventario.obtenerUltimoError());
        }
        // Calcular el total con los descuentos correspondientes
        double totalVenta = servicioVenta.calcularTotalVenta(venta, categoriasPorArticulo);
        // Validar el pago en efectivo
        if (pago instanceof PagoEfectivo) {
            PagoEfectivo pagoEfectivo = (PagoEfectivo) pago;
            if (pagoEfectivo.obtenerCantidadRecibida() < totalVenta) {
                throw new ExcepcionProcesamientoVenta("La cantidad recibida es insuficiente para completar la venta.");
            }
            pagoEfectivo.establecerImporte(totalVenta);
            pagoEfectivo.calcularCambio();
        } else {
            pago.establecerImporte(totalVenta);
        }
        // Descontar las existencias
        if (!servicioInventario.descontarExistencias(venta)) {
            throw new ExcepcionProcesamientoVenta(servicioInventario.obtenerUltimoError());
        }
        // Registrar el pago y generar el ticket
        venta.asignarPago(pago);
        try {
            return new Ticket(venta);
        } catch (ExcepcionTicket e) {
            throw new ExcepcionProcesamientoVenta("No se pudo generar el ticket: " + e.getMessage(), e);
        }
    }
}
