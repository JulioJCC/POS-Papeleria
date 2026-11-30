// Version 0.1.2
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import codigoFuente.modelo.Categoria;
import codigoFuente.modelo.Insumo;
import codigoFuente.modelo.DetalleVenta;
import codigoFuente.modelo.Reporte;
import codigoFuente.modelo.Ticket;
import codigoFuente.modelo.articulo.Producto;
import codigoFuente.modelo.articulo.Servicio;
import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.modelo.pago.Pago;
import codigoFuente.modelo.pago.PagoEfectivo;
import codigoFuente.modelo.pago.PagoTarjeta;
import codigoFuente.modelo.pago.PagoTransferencia;
import codigoFuente.servicio.ServicioVenta;
import codigoFuente.servicio.ServicioInventario;
import codigoFuente.servicio.ServicioProcesamientoVenta;
import codigoFuente.utilidades.DatosPrueba;

public class App {
    public static void main(String[] args) {
        // Cargar datos de prueba
        List<Categoria> categorias = DatosPrueba.obtenerCategorias();
        List<Insumo> insumos = DatosPrueba.obtenerInsumos();
        List<Producto> productos = DatosPrueba.obtenerProductos(categorias);
        List<Servicio> servicios = DatosPrueba.obtenerServicios();
        List<Descuento> descuentos = DatosPrueba.obtenerTodosLosDescuentos();
        // Mostrar cantidades
        System.out.println("========== DATOS DE PRUEBA ==========");
        System.out.println("Categorías: " + categorias.size());
        System.out.println("Insumos: " + insumos.size());
        System.out.println("Productos: " + productos.size());
        System.out.println("Servicios: " + servicios.size());
        System.out.println("Descuentos: " + descuentos.size());
        // Verificar setters
        DatosPrueba.verificarSetters();
        // Crear mapa de categorías por artículo
        Map<String, String> categoriasPorArticulo = new HashMap<>();
        for (Producto producto : productos) {
            categoriasPorArticulo.put(
                producto.obtenerIdArticulo(),
                producto.obtenerCategoriaProducto().obtenerIdCategoria()
            );
        }
        // Crear servicios
        ServicioVenta servicioVenta = new ServicioVenta();
        ServicioInventario servicioInventario = new ServicioInventario(productos, servicios, insumos);
        ServicioProcesamientoVenta servicioProcesamiento = new ServicioProcesamientoVenta(servicioVenta, servicioInventario, categoriasPorArticulo);
        // Procesar ventas de prueba
        List<Ticket> tickets = DatosPrueba.procesarVentasPrueba(servicioProcesamiento);
        // Generar reporte
        Reporte reporte = DatosPrueba.obtenerReportePrueba(tickets);
        // Imprimir reporte
        imprimirReporte(reporte);
        // Imprimir inventario actualizado
        imprimirInventario(productos, insumos);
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
        System.out.println("Total de ventas: $" + reporte.calcularTotalVentas());
        System.out.println("Promedio por venta: $" + reporte.calcularPromedioVenta());
        for (Ticket ticket : reporte.obtenerTickets()) {
            System.out.println("\n----------------------------------------");
            System.out.println("TICKET: " + ticket.obtenerIdVenta());
            System.out.println("Fecha: " + ticket.obtenerFechaVenta());
            System.out.println("----------------------------------------");
            System.out.println("DETALLES:");
            for (DetalleVenta detalle : ticket.obtenerDetallesVenta()) {
                System.out.println("Artículo: " + detalle.obtenerNombreArticulo());
                System.out.println("Cantidad: " + detalle.obtenerCantidad());
                System.out.println("Precio unitario: $" + detalle.obtenerPrecioUnitario());
                System.out.println("Subtotal: $" + detalle.obtenerSubtotal());
                System.out.println();
            }
            System.out.println("Subtotal de artículos: $" + ticket.calcularSubtotalVenta());
            System.out.println("DESCUENTOS:");
            if (ticket.obtenerDescuentos().isEmpty()) {
                System.out.println("Sin descuentos");
            } else {
                for (Descuento descuento : ticket.obtenerDescuentos()) {
                    System.out.println(descuento.obtenerNombreDescuento() + ": " + descuento.obtenerPorcentajeDescuento() + "%");
                }
            }
            System.out.println("Total pagado: $" + ticket.calcularTotalPagado());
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
    // =========================
    // IMPRESIÓN DEL INVENTARIO
    // =========================
    public static void imprimirInventario(List<Producto> productos, List<Insumo> insumos) {
        System.out.println("\n========================================");
        System.out.println("          INVENTARIO ACTUALIZADO");
        System.out.println("========================================");
        System.out.println("\nPRODUCTOS:");
        for (Producto producto : productos) {
            System.out.println(producto.obtenerIdArticulo() + " | " + producto.obtenerNombreArticulo() + " | Existencias: " + producto.obtenerCantidadProducto());
        }
        System.out.println("\nINSUMOS:");
        for (Insumo insumo : insumos) {
            System.out.println(insumo.obtenerIdInsumo() + " | " + insumo.obtenerNombreInsumo() + " | Cantidad: " + insumo.obtenerCantidadInsumo() + " " + insumo.obtenerUnidadDeMedidaInsumo());
        }
        System.out.println("\n========================================");
        System.out.println("       FIN DEL INVENTARIO");
        System.out.println("========================================");
    }
}