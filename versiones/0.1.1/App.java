//version 0.1.1
import java.util.List;
import codigoFuente.modelo.Categoria;
import codigoFuente.modelo.Insumo;
import codigoFuente.modelo.DetalleVenta;
import codigoFuente.modelo.Venta;
import codigoFuente.modelo.Reporte;
import codigoFuente.modelo.Ticket;
import codigoFuente.modelo.articulo.Producto;
import codigoFuente.modelo.articulo.Servicio;
import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.modelo.pago.Pago;
import codigoFuente.modelo.pago.PagoEfectivo;
import codigoFuente.modelo.pago.PagoTarjeta;
import codigoFuente.modelo.pago.PagoTransferencia;
import codigoFuente.utilidades.DatosPrueba;

public class App {
    public static void main(String[] args) {
        //Cargar datos de prueba
        List<Categoria> categorias = DatosPrueba.obtenerCategorias();
        List<Insumo> insumos = DatosPrueba.obtenerInsumos();
        List<Producto> productos = DatosPrueba.obtenerProductos(categorias);
        List<Servicio> servicios = DatosPrueba.obtenerServicios();
        List<Descuento> descuentos = DatosPrueba.obtenerTodosLosDescuentos();
        //Mostrar cantidades
        System.out.println("========== DATOS DE PRUEBA ==========");
        System.out.println("Categorías: " + categorias.size());
        System.out.println("Insumos: " + insumos.size());
        System.out.println("Productos: " + productos.size());
        System.out.println("Servicios: " + servicios.size());
        System.out.println("Descuentos: " + descuentos.size());
        //Verificar setters
        DatosPrueba.verificarSetters();
        //Crear ventas y reporte
        List<Venta> ventas = DatosPrueba.obtenerVentasPrueba();
        Reporte reporte = DatosPrueba.obtenerReportePrueba(ventas);
        //Imprimir reporte
        imprimirReporte(reporte);
    }
    // =========================
    // IMPRESIÓN DEL REPORTE
    // =========================
    public static void imprimirReporte(Reporte reporte) {
        System.out.println("\n========================================");
        System.out.println("             REPORTE DE VENTAS");
        System.out.println("========================================");
        System.out.println("ID del reporte: " + reporte.obtenerIdReporte());
        System.out.println("Fecha: " + reporte.obtenerFechaReporte());
        System.out.println("Cantidad de tickets: " + reporte.obtenerTickets().size());
        for (Ticket ticket : reporte.obtenerTickets()) {
            System.out.println("\n----------------------------------------");
            System.out.println("TICKET: " + ticket.obtenerIdVenta());
            System.out.println("Fecha: " + ticket.obtenerFechaVenta());
            System.out.println("----------------------------------------");
            System.out.println("DETALLES:");
            double subtotalVenta = 0;
            for (DetalleVenta detalle : ticket.obtenerDetallesVenta()) {
                System.out.println("Artículo: " + detalle.obtenerNombreArticulo());
                System.out.println("Cantidad: " + detalle.obtenerCantidad());
                System.out.println("Precio unitario: $" + detalle.obtenerPrecioUnitario());
                System.out.println("Subtotal: $" + detalle.obtenerSubtotal());
                subtotalVenta += detalle.obtenerSubtotal();
                System.out.println();
            }
            System.out.println("Subtotal de artículos: $" + subtotalVenta);
            System.out.println("DESCUENTOS:");
            if (ticket.obtenerDescuentos().isEmpty()) {
                System.out.println("Sin descuentos");
            } else {
                for (Descuento descuento : ticket.obtenerDescuentos()) {
                    System.out.println(descuento.obtenerNombreDescuento() + ": " + descuento.obtenerPorcentajeDescuento() + "%");
                }
            }
            imprimirPago(ticket.obtenerPago());
            System.out.println("----------------------------------------");
        }
        System.out.println("\n========================================");
        System.out.println("       FIN DEL REPORTE DE VENTAS");
        System.out.println("========================================");
    }
    // =========================
    // IMPRESIÓN DEL PAGO
    // =========================
    public static void imprimirPago(Pago pago) {
        System.out.println("PAGO:");
        if (pago == null) {
            System.out.println("Sin pago registrado");
        } else {
            System.out.println("ID del pago: " + pago.obtenerIdPago());
            System.out.println("Importe: $" + pago.obtenerImporte());
            if (pago instanceof PagoEfectivo) {
                PagoEfectivo efectivo = (PagoEfectivo) pago;
                System.out.println("Tipo: Efectivo");
                System.out.println("Cantidad recibida: $" + efectivo.obtenerCantidadRecibida());
                System.out.println("Cambio: $" + efectivo.obtenerCambio());
            } else if (pago instanceof PagoTarjeta) {
                System.out.println("Tipo: Tarjeta");
            } else if (pago instanceof PagoTransferencia) {
                System.out.println("Tipo: Transferencia");
            }
        }
    }
}