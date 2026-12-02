import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import codigoFuente.modelo.DetalleVenta;
import codigoFuente.modelo.Ticket;
import codigoFuente.modelo.Venta;
import codigoFuente.modelo.Categoria;
import codigoFuente.modelo.Insumo;
import codigoFuente.modelo.articulo.Producto;
import codigoFuente.modelo.articulo.Servicio;
import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.modelo.pago.Pago;
import codigoFuente.modelo.pago.PagoTarjeta;
import codigoFuente.modelo.pago.PagoEfectivo;
import codigoFuente.modelo.pago.PagoTransferencia;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.servicio.ServicioVenta;
import codigoFuente.servicio.ServicioInventario;
import codigoFuente.servicio.ServicioProcesamientoVenta;

public class App {
    public static void main(String[] args) {
        GestorDatos gestorDatos = new GestorDatos();
        try {
            System.out.println("Cargando datos...");
            gestorDatos.cargarDatos();
            System.out.println("Datos cargados correctamente.");
            List<Producto> productos = gestorDatos.obtenerProductos();
            List<Servicio> servicios = gestorDatos.obtenerServicios();
            List<Insumo> insumos = gestorDatos.obtenerInsumos();
            List<Descuento> descuentos = gestorDatos.obtenerDescuentos();
            // Buscar productos.
            Producto cuaderno = buscarProducto(productos, "ART001");
            Producto lapiz = buscarProducto(productos, "ART006");
            Producto colores = buscarProducto(productos, "ART009");
            // Buscar servicios.
            Servicio impresionBN = buscarServicio(servicios, "ART026");
            Servicio impresionColor = buscarServicio(servicios, "ART027");
            // Buscar descuentos por artículo.
            Descuento descuentoLapiz = buscarDescuento(descuentos, "DES001");
            Descuento descuentoCuaderno = buscarDescuento(descuentos, "DES002");
            Descuento descuentoColores = buscarDescuento(descuentos, "DES003");
            // Buscar descuentos por categoría.
            Descuento descuentoPapeleria = buscarDescuento(descuentos, "DES006");
            Descuento descuentoEscolar = buscarDescuento(descuentos, "DES007");
            // Buscar descuentos por venta.
            Descuento descuentoVenta1 = buscarDescuento(descuentos, "DES011");
            Descuento descuentoVenta2 = buscarDescuento(descuentos, "DES012");
            // Comprobar que se encontraron todos los elementos.
            if (cuaderno == null || lapiz == null || colores == null || impresionBN == null || impresionColor == null || descuentoLapiz == null || descuentoCuaderno == null || descuentoColores == null || descuentoPapeleria == null || descuentoEscolar == null || descuentoVenta1 == null || descuentoVenta2 == null) {
                throw new IllegalStateException("No se encontraron todos los productos, servicios o descuentos necesarios.");
            }
            // Crear el mapa de categorías de los productos.
            Map<String, String> categoriasPorArticulo = new HashMap<>();
            for (Producto producto : productos) {
                Categoria categoria = producto.obtenerCategoriaProducto();
                if (categoria != null) {
                    categoriasPorArticulo.put(producto.obtenerIdArticulo(), categoria.obtenerIdCategoria());
                }
            }
            // Crear los servicios necesarios para procesar la venta.
            ServicioVenta servicioVenta = new ServicioVenta();
            ServicioInventario servicioInventario = new ServicioInventario(productos, servicios, insumos);
            ServicioProcesamientoVenta servicioProcesamiento =new ServicioProcesamientoVenta( servicioVenta, servicioInventario, categoriasPorArticulo);
            // Crear la venta.
            String sufijo = String.valueOf(System.currentTimeMillis());
            Venta venta = new Venta("VEN" + sufijo);
            // Agregar productos y servicios a la venta.
            venta.agregarDetalle(new DetalleVenta("DET" + sufijo + "01", cuaderno.obtenerIdArticulo(), cuaderno.obtenerNombreArticulo(), 2, cuaderno.obtenerPrecioArticulo()));
            venta.agregarDetalle(new DetalleVenta("DET" + sufijo + "02", lapiz.obtenerIdArticulo(), lapiz.obtenerNombreArticulo(), 3, lapiz.obtenerPrecioArticulo()));
            venta.agregarDetalle(new DetalleVenta("DET" + sufijo + "03", colores.obtenerIdArticulo(), colores.obtenerNombreArticulo(), 2, colores.obtenerPrecioArticulo()));
            venta.agregarDetalle(new DetalleVenta("DET" + sufijo + "04", impresionBN.obtenerIdArticulo(), impresionBN.obtenerNombreArticulo(), 5, impresionBN.obtenerPrecioArticulo()));
            venta.agregarDetalle(new DetalleVenta("DET" + sufijo + "05", impresionColor.obtenerIdArticulo(), impresionColor.obtenerNombreArticulo(), 3, impresionColor.obtenerPrecioArticulo()));
            // Agregar los siete descuentos a la venta.
            venta.agregarDescuento(descuentoLapiz);
            venta.agregarDescuento(descuentoCuaderno);
            venta.agregarDescuento(descuentoColores);
            venta.agregarDescuento(descuentoPapeleria);
            venta.agregarDescuento(descuentoEscolar);
            venta.agregarDescuento(descuentoVenta1);
            venta.agregarDescuento(descuentoVenta2);
            // Calcular el total antes de procesar el pago.
            double totalVenta = servicioVenta.calcularTotalVenta(venta, categoriasPorArticulo);
            System.out.printf(Locale.US, "%nTotal de la venta después de descuentos: $%.2f%n", totalVenta);
            // Crear un pago con número de tarjeta ficticio para pruebas.
            PagoTarjeta pago = new PagoTarjeta("PAG" + sufijo, 0, "4111111111111111");
            // Procesar la venta.
            System.out.println("\nProcesando venta...");
            Ticket ticket = servicioProcesamiento.procesarVenta(venta, pago);
            // Agregar el nuevo ticket al historial.
            gestorDatos.obtenerTickets().add(ticket);
            // Guardar los cambios en los archivos JSON.
            gestorDatos.guardarDatos();
            System.out.println("Venta procesada correctamente.");
            System.out.println("Datos guardados correctamente.");
            // Imprimir todos los tickets almacenados.
            System.out.println("\n\n========== HISTORIAL DE TICKETS ==========");
            for (Ticket ticketGuardado : gestorDatos.obtenerTickets()) {
                imprimirTicket(ticketGuardado);
            }
            System.out.println("\nTotal de tickets almacenados: "
                + gestorDatos.obtenerTickets().size());
        } catch (Exception e) {
            System.out.println("\nError: " + e.getMessage());
            e.printStackTrace();
        }
    }
    private static Producto buscarProducto(List<Producto> productos, String idArticulo) {
        for (Producto producto : productos) {
            if (producto.obtenerIdArticulo().equals(idArticulo)) {
                return producto;
            }
        }
        return null;
    }
    private static Servicio buscarServicio(List<Servicio> servicios, String idArticulo) {
        for (Servicio servicio : servicios) {
            if (servicio.obtenerIdArticulo().equals(idArticulo)) {
                return servicio;
            }
        }
        return null;
    }
    private static Descuento buscarDescuento(List<Descuento> descuentos, String idDescuento ) {
        for (Descuento descuento : descuentos) {
            if (descuento.obtenerIdDescuento().equals(idDescuento)) {
                return descuento;
            }
        }
        return null;
    }
    private static void imprimirTicket(Ticket ticket) {
        System.out.println("\n==============================================");
        System.out.println("                POS - PAPELERÍA");
        System.out.println("==============================================");
        System.out.println("Ticket: " + ticket.obtenerIdVenta());
        System.out.println("Fecha: " + ticket.obtenerFechaVenta());
        System.out.println("----------------------------------------------");
        System.out.printf(Locale.US, "%-23s %6s %12s%n", "Artículo", "Cant.", "Subtotal");
        System.out.println("----------------------------------------------");
        for (DetalleVenta detalle : ticket.obtenerDetallesVenta()) {
            System.out.printf(Locale.US, "%-23s %6.2f $%11.2f%n", detalle.obtenerNombreArticulo(), detalle.obtenerCantidad(), detalle.obtenerSubtotal());
        }
        System.out.println("----------------------------------------------");
        System.out.println("DESCUENTOS APLICADOS:");
        if (ticket.obtenerDescuentos().isEmpty()) {
            System.out.println("Sin descuentos.");
        } else {
            for (Descuento descuento : ticket.obtenerDescuentos()) {
                System.out.printf(Locale.US, "- %s (%.2f%%)%n", descuento.obtenerNombreDescuento(), descuento.obtenerPorcentajeDescuento());
            }
        }
        double subtotal = ticket.calcularSubtotalVenta();
        double total = ticket.calcularTotalPagado();
        double totalDescuentos = subtotal - total;
        System.out.println("----------------------------------------------");
        System.out.printf(Locale.US, "Subtotal:           $%12.2f%n", subtotal);
        System.out.printf(Locale.US, "Descuentos totales: $%12.2f%n", totalDescuentos);
        System.out.printf(Locale.US, "TOTAL PAGADO:       $%12.2f%n", total);
        // Mostrar información del método de pago.
        Pago pago = ticket.obtenerPago();
        System.out.println("----------------------------------------------");
        System.out.println("MÉTODO DE PAGO:");
        if (pago instanceof PagoTarjeta) {
            PagoTarjeta pagoTarjeta = (PagoTarjeta) pago;
            String numero = pagoTarjeta.obtenerNumeroDeTarjeta();
            String digitos = numero.replaceAll("[^0-9]", "");
            String ultimos = digitos.substring(Math.max(0, digitos.length() - 4));
            System.out.println("Tipo: Tarjeta");
            System.out.println("Tarjeta: **** **** **** " + ultimos);
        } else if (pago instanceof PagoEfectivo) {
            PagoEfectivo pagoEfectivo = (PagoEfectivo) pago;
            System.out.println("Tipo: Efectivo");
            System.out.printf(Locale.US, "Cantidad recibida: $%.2f%n", pagoEfectivo.obtenerCantidadRecibida());
            System.out.printf(Locale.US, "Cambio: $%.2f%n", pagoEfectivo.obtenerCambio());
        } else if (pago instanceof PagoTransferencia) {
            System.out.println("Tipo: Transferencia");
        }
        System.out.println("==============================================");
        System.out.println("          ¡Gracias por su compra!");
        System.out.println("==============================================");
    }
}
