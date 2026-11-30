package codigoFuente.utilidades;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import codigoFuente.modelo.Categoria;
import codigoFuente.modelo.Insumo;
import codigoFuente.modelo.Reporte;
import codigoFuente.modelo.Ticket;
import codigoFuente.modelo.articulo.Producto;
import codigoFuente.modelo.articulo.Servicio;
import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.modelo.descuento.DescuentoArticulo;
import codigoFuente.modelo.descuento.DescuentoCategoria;
import codigoFuente.modelo.descuento.DescuentoVenta;
import codigoFuente.modelo.DetalleVenta;
import codigoFuente.modelo.Venta;
import codigoFuente.modelo.pago.PagoEfectivo;
import codigoFuente.modelo.pago.PagoTarjeta;
import codigoFuente.servicio.ServicioProcesamientoVenta;

public class DatosPrueba {
    // =========================
    // CATEGORÍAS
    // =========================
    public static List<Categoria> obtenerCategorias() {
        List<Categoria> categorias = new ArrayList<>();
        categorias.add(new Categoria("CAT001", "Papelería", "Artículos de papel y escritura"));
        categorias.add(new Categoria("CAT002", "Escolar", "Material escolar y educativo"));
        categorias.add(new Categoria("CAT003", "Oficina", "Artículos para oficina"));
        categorias.add(new Categoria("CAT004", "Manualidades", "Material para trabajos manuales"));
        categorias.add(new Categoria("CAT005", "Accesorios", "Accesorios y complementos"));
        return categorias;
    }
    // =========================
    // INSUMOS
    // =========================
    public static List<Insumo> obtenerInsumos() {
        List<Insumo> insumos = new ArrayList<>();
        insumos.add(new Insumo("INS001", "Papel bond", 5000, "hojas", 0.08));
        insumos.add(new Insumo("INS002", "Tinta negra", 1000, "ml", 0.35));
        insumos.add(new Insumo("INS003", "Tinta cian", 500, "ml", 0.40));
        insumos.add(new Insumo("INS004", "Tinta magenta", 500, "ml", 0.40));
        insumos.add(new Insumo("INS005", "Tinta amarilla", 500, "ml", 0.40));
        insumos.add(new Insumo("INS006", "Cartulina", 300, "hojas", 1.50));
        insumos.add(new Insumo("INS007", "Papel fotográfico", 200, "hojas", 2.50));
        insumos.add(new Insumo("INS008", "Material de engargolado", 100, "unidades", 3.00));
        return insumos;
    }
    // =========================
    // PRODUCTOS
    // =========================
    public static List<Producto> obtenerProductos(List<Categoria> categorias) {
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("ART001", "Cuaderno profesional", "Cuaderno de 100 hojas", 45.00, true, "PROD001", 50, categorias.get(0)));
        productos.add(new Producto("ART002", "Libreta pequeña", "Libreta de bolsillo", 25.00, true, "PROD002", 40, categorias.get(0)));
        productos.add(new Producto("ART003", "Resma de papel", "Paquete de 500 hojas", 120.00, true, "PROD003", 20, categorias.get(0)));
        productos.add(new Producto("ART004", "Block de notas", "Block de notas adhesivas", 35.00, true, "PROD004", 30, categorias.get(0)));
        productos.add(new Producto("ART005", "Papel milimétrico", "Paquete de papel milimétrico", 55.00, true, "PROD005", 15, categorias.get(0)));
        productos.add(new Producto("ART006", "Lápiz HB", "Lápiz de grafito", 8.00, true, "PROD006", 100, categorias.get(1)));
        productos.add(new Producto("ART007", "Borrador blanco", "Borrador para lápiz", 6.00, true, "PROD007", 80, categorias.get(1)));
        productos.add(new Producto("ART008", "Juego de geometría", "Regla, escuadras y transportador", 35.00, true, "PROD008", 25, categorias.get(1)));
        productos.add(new Producto("ART009", "Colores", "Caja con 12 colores", 48.00, true, "PROD009", 35, categorias.get(1)));
        productos.add(new Producto("ART010", "Pegamento escolar", "Pegamento líquido de 125 ml", 22.00, true, "PROD010", 40, categorias.get(1)));
        productos.add(new Producto("ART011", "Bolígrafo azul", "Bolígrafo de tinta azul", 7.00, true, "PROD011", 120, categorias.get(2)));
        productos.add(new Producto("ART012", "Bolígrafo negro", "Bolígrafo de tinta negra", 7.00, true, "PROD012", 100, categorias.get(2)));
        productos.add(new Producto("ART013", "Marcador permanente", "Marcador de punta gruesa", 18.00, true, "PROD013", 45, categorias.get(2)));
        productos.add(new Producto("ART014", "Corrector líquido", "Corrector de 20 ml", 15.00, true, "PROD014", 30, categorias.get(2)));
        productos.add(new Producto("ART015", "Folder tamaño carta", "Folder de cartón", 5.00, true, "PROD015", 150, categorias.get(2)));
        productos.add(new Producto("ART016", "Pintura acrílica", "Pintura acrílica de 100 ml", 32.00, true, "PROD016", 25, categorias.get(3)));
        productos.add(new Producto("ART017", "Pinceles", "Juego de 6 pinceles", 65.00, true, "PROD017", 15, categorias.get(3)));
        productos.add(new Producto("ART018", "Foami", "Lámina de foami tamaño carta", 8.00, true, "PROD018", 80, categorias.get(3)));
        productos.add(new Producto("ART019", "Cartulina de colores", "Cartulina tamaño carta", 6.00, true, "PROD019", 100, categorias.get(3)));
        productos.add(new Producto("ART020", "Silicón en barra", "Barra de silicón delgada", 4.00, true, "PROD020", 90, categorias.get(3)));
        productos.add(new Producto("ART021", "Tijeras", "Tijeras escolares", 25.00, true, "PROD021", 30, categorias.get(4)));
        productos.add(new Producto("ART022", "Cinta adhesiva", "Cinta transparente", 12.00, true, "PROD022", 50, categorias.get(4)));
        productos.add(new Producto("ART023", "Regla de 30 cm", "Regla de plástico", 10.00, true, "PROD023", 40, categorias.get(4)));
        productos.add(new Producto("ART024", "Sacapuntas", "Sacapuntas sencillo", 9.00, true, "PROD024", 60, categorias.get(4)));
        productos.add(new Producto("ART025", "Estuche escolar", "Estuche para lápices", 55.00, true, "PROD025", 20, categorias.get(4)));
        return productos;
    }
    // =========================
    // SERVICIOS
    // =========================
    public static List<Servicio> obtenerServicios() {
        List<Servicio> servicios = new ArrayList<>();
        servicios.add(new Servicio("ART026", "Impresión blanco y negro", "Impresión en papel bond", 2.00, true, Map.of("INS001", 1.0, "INS002", 0.5)));
        servicios.add(new Servicio("ART027", "Impresión a color", "Impresión a color en papel bond", 8.00, true, Map.of("INS001", 1.0, "INS003", 0.2, "INS004", 0.2)));
        servicios.add(new Servicio("ART028", "Fotocopia", "Copia de documento", 1.50, true, Map.of("INS001", 1.0, "INS002", 0.3)));
        servicios.add(new Servicio("ART029", "Impresión fotográfica", "Impresión en papel fotográfico", 15.00, true, Map.of("INS007", 1.0, "INS003", 0.2, "INS004", 0.2)));
        servicios.add(new Servicio("ART030", "Engargolado sencillo", "Engargolado de documentos", 35.00, true, Map.of("INS008", 1.0)));
        servicios.add(new Servicio("ART031", "Engargolado con portada", "Engargolado con portada impresa", 50.00, true, Map.of("INS008", 1.0, "INS001", 2.0, "INS002", 0.5)));
        servicios.add(new Servicio("ART032", "Impresión de imágenes", "Impresión de imágenes a color", 12.00, true, Map.of("INS001", 1.0, "INS003", 0.3, "INS005", 0.3)));
        servicios.add(new Servicio("ART033", "Impresión de documentos", "Impresión de documentos a color", 10.00, true, Map.of("INS001", 2.0, "INS003", 0.2)));
        return servicios;
    }
    // =========================
    // DESCUENTOS POR ARTÍCULO
    // =========================
    public static List<Descuento> obtenerDescuentosArticulo() {
        List<Descuento> descuentos = new ArrayList<>();
        descuentos.add(new DescuentoArticulo("DES001", "Lápiz con descuento", "Descuento en lápiz HB", 10.0, true, "ART006"));
        descuentos.add(new DescuentoArticulo("DES002", "Cuaderno con descuento", "Descuento en cuaderno profesional", 15.0, true, "ART001"));
        descuentos.add(new DescuentoArticulo("DES003", "Colores con descuento", "Descuento en caja de colores", 5.0, true, "ART009"));
        descuentos.add(new DescuentoArticulo("DES004", "Estuche con descuento", "Descuento en estuche escolar", 20.0, true, "ART025"));
        descuentos.add(new DescuentoArticulo("DES005", "Pintura con descuento", "Descuento en pintura acrílica", 10.0, true, "ART016"));
        return descuentos;
    }
    // =========================
    // DESCUENTOS POR CATEGORÍA
    // =========================
    public static List<Descuento> obtenerDescuentosCategoria() {
        List<Descuento> descuentos = new ArrayList<>();
        descuentos.add(new DescuentoCategoria("DES006", "Descuento en papelería", "Descuento en artículos de papelería", 5.0, true, "CAT001"));
        descuentos.add(new DescuentoCategoria("DES007", "Descuento escolar", "Descuento en productos escolares", 10.0, true, "CAT002"));
        descuentos.add(new DescuentoCategoria("DES008", "Descuento de oficina", "Descuento en artículos de oficina", 8.0, true, "CAT003"));
        descuentos.add(new DescuentoCategoria("DES009", "Descuento en manualidades", "Descuento en materiales de manualidades", 12.0, true, "CAT004"));
        descuentos.add(new DescuentoCategoria("DES010", "Descuento en accesorios", "Descuento en accesorios", 7.0, true, "CAT005"));
        return descuentos;
    }
    // =========================
    // DESCUENTOS POR VENTA
    // =========================
    public static List<Descuento> obtenerDescuentosVenta() {
        List<Descuento> descuentos = new ArrayList<>();
        descuentos.add(new DescuentoVenta("DES011", "Descuento de bienvenida", "Descuento para nuevos clientes", 5.0, true));
        descuentos.add(new DescuentoVenta("DES012", "Descuento de temporada", "Descuento especial de temporada", 10.0, true));
        descuentos.add(new DescuentoVenta("DES013", "Descuento por compra grande", "Descuento por compra de alto importe", 15.0, true));
        descuentos.add(new DescuentoVenta("DES014", "Descuento especial", "Descuento promocional", 8.0, true));
        descuentos.add(new DescuentoVenta("DES015", "Descuento de aniversario", "Descuento por aniversario de la tienda", 20.0, true));
        return descuentos;
    }
    // =========================
    // TODOS LOS DESCUENTOS
    // =========================
    public static List<Descuento> obtenerTodosLosDescuentos() {
        List<Descuento> descuentos = new ArrayList<>();
        descuentos.addAll(obtenerDescuentosArticulo());
        descuentos.addAll(obtenerDescuentosCategoria());
        descuentos.addAll(obtenerDescuentosVenta());
        return descuentos;
    }
    // =========================
    // PROCESAR VENTAS DE PRUEBA
    // =========================
    public static List<Ticket> procesarVentasPrueba(ServicioProcesamientoVenta servicioProcesamiento) {
        List<Ticket> tickets = new ArrayList<>();
        // Primera venta
        Venta venta1 = new Venta("VEN001");
        venta1.agregarDetalle(new DetalleVenta("DET001", "ART001", "Cuaderno profesional", 2, 45.00));
        venta1.agregarDetalle(new DetalleVenta("DET002", "ART006", "Lápiz HB", 3, 8.00));
        venta1.agregarDescuento(new DescuentoArticulo("DES001", "Lápiz con descuento", "Descuento en lápiz HB", 10.0, true, "ART006"));
        PagoTarjeta pago1 = new PagoTarjeta("PAG001", 0, "1234567890123456");
        tickets.add(servicioProcesamiento.procesarVenta(venta1, pago1));
        // Segunda venta
        Venta venta2 = new Venta("VEN002");
        venta2.agregarDetalle(new DetalleVenta("DET003", "ART026", "Impresión blanco y negro", 20, 2.00));
        venta2.agregarDetalle(new DetalleVenta("DET004", "ART030", "Engargolado sencillo", 1, 35.00));
        venta2.agregarDescuento(new DescuentoVenta("DES011", "Descuento de bienvenida", "Descuento para nuevos clientes", 5.0, true));
        PagoEfectivo pago2 = new PagoEfectivo("PAG002", 0, 100.00, 0);
        tickets.add(servicioProcesamiento.procesarVenta(venta2, pago2));
        return tickets;
    }
    // =========================
    // REPORTE DE PRUEBA
    // =========================
    public static Reporte obtenerReportePrueba(List<Ticket> tickets) {
        String fechaReporte;
        if (tickets.isEmpty()) {
            fechaReporte = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yy"));
        } else {
            fechaReporte = tickets.get(0).obtenerFechaVenta().substring(0, 8);
        }
        Reporte reporte = new Reporte("REP001", fechaReporte);
        for (Ticket ticket : tickets) {
            reporte.agregarTicket(ticket);
        }
        return reporte;
    }
    // =========================
    // PRUEBA DE SETTERS
    // =========================
    public static void verificarSetters() {
        System.out.println("\n========== PRUEBA DE SETTERS ==========");
        // Categoria
        Categoria categoria = new Categoria("", null, "   ");
        System.out.println("\nCategoria con valores inválidos:");
        System.out.println(categoria.obtenerIdCategoria() + " | " + categoria.obtenerNombreCategoria() + " | " + categoria.obtenerDescripcionCategoria());
        categoria.establecerIdCategoria("CAT999");
        categoria.establecerNombreCategoria("Prueba");
        categoria.establecerDescripcionCategoria("Categoría de prueba");
        System.out.println("Categoria con valores válidos:");
        System.out.println(categoria.obtenerIdCategoria() + " | " + categoria.obtenerNombreCategoria() + " | " + categoria.obtenerDescripcionCategoria());
        // Insumo
        Insumo insumo = new Insumo("", "", -10, "", -5);
        System.out.println("\nInsumo con valores inválidos:");
        System.out.println(insumo.obtenerIdInsumo() + " | " + insumo.obtenerNombreInsumo() + " | " + insumo.obtenerCantidadInsumo() + " | " + insumo.obtenerCostoPorUnidadInsumo());
        insumo.establecerIdInsumo("INS999");
        insumo.establecerNombreInsumo("Insumo de prueba");
        insumo.establecerCantidadInsumo(100);
        insumo.establecerUnidadDeMedidaInsumo("unidades");
        insumo.establecerCostoPorUnidadInsumo(2.5);
        System.out.println("Insumo con valores válidos:");
        System.out.println(insumo.obtenerIdInsumo() + " | " + insumo.obtenerNombreInsumo() + " | " + insumo.obtenerCantidadInsumo() + " | " + insumo.obtenerCostoPorUnidadInsumo());
        // Producto
        Producto producto = new Producto("", "", "", -10, true, "", -5, null);
        System.out.println("\nProducto con valores inválidos:");
        System.out.println(producto.obtenerIdArticulo() + " | " + producto.obtenerNombreArticulo() + " | " + producto.obtenerPrecioArticulo() + " | " + producto.obtenerCodigoProducto() + " | " + producto.obtenerCantidadProducto());
        producto.establecerIdArticulo("ART999");
        producto.establecerNombreArticulo("Producto de prueba");
        producto.establecerPrecioArticulo(50);
        producto.establecerCodigoProducto("PROD999");
        producto.establecerCantidadProducto(20);
        System.out.println("Producto con valores válidos:");
        System.out.println(producto.obtenerIdArticulo() + " | " + producto.obtenerNombreArticulo() + " | " + producto.obtenerPrecioArticulo() + " | " + producto.obtenerCodigoProducto() + " | " + producto.obtenerCantidadProducto());
        // DetalleVenta
        DetalleVenta detalle = new DetalleVenta("", "", "", -2, -5);
        System.out.println("\nDetalleVenta con valores inválidos:");
        System.out.println(detalle.obtenerIdDetalleVenta() + " | " + detalle.obtenerIdArticulo() + " | " + detalle.obtenerCantidad() + " | " + detalle.obtenerPrecioUnitario() + " | " + detalle.obtenerSubtotal());
        detalle.establecerIdDetalleVenta("DET999");
        detalle.establecerIdArticulo("ART999");
        detalle.establecerNombreArticulo("Artículo de prueba");
        detalle.establecerCantidad(2);
        detalle.establecerPrecioUnitario(10);
        System.out.println("DetalleVenta con valores válidos:");
        System.out.println(detalle.obtenerIdDetalleVenta() + " | " + detalle.obtenerIdArticulo() + " | " + detalle.obtenerCantidad() + " | " + detalle.obtenerPrecioUnitario() + " | " + detalle.obtenerSubtotal());
        // Venta
        Venta venta = new Venta("");
        System.out.println("\nVenta con valores inválidos:");
        System.out.println(venta.obtenerIdVenta());
        venta.establecerIdVenta("VEN999");
        System.out.println("Venta con valores válidos:");
        System.out.println(venta.obtenerIdVenta());
        // Descuento
        Descuento descuento = new DescuentoVenta("", "", "", 150, true);
        System.out.println("\nDescuento con valores inválidos:");
        System.out.println(descuento.obtenerIdDescuento() + " | " + descuento.obtenerNombreDescuento() + " | " + descuento.obtenerPorcentajeDescuento());
        descuento.establecerIdDescuento("DES999");
        descuento.establecerNombreDescuento("Descuento de prueba");
        descuento.establecerPorcentajeDescuento(10);
        System.out.println("Descuento con valores válidos:");
        System.out.println(descuento.obtenerIdDescuento() + " | " + descuento.obtenerNombreDescuento() + " | " + descuento.obtenerPorcentajeDescuento());
        // Pago
        PagoEfectivo pago = new PagoEfectivo("", -100, -50, -20);
        System.out.println("\nPago con valores inválidos:");
        System.out.println(pago.obtenerIdPago() + " | " + pago.obtenerImporte() + " | " + pago.obtenerCantidadRecibida() + " | " + pago.obtenerCambio());
        pago.establecerIdPago("PAG999");
        pago.establecerImporte(100);
        pago.establecerCantidadRecibida(150);
        pago.establecerCambio(50);
        System.out.println("Pago con valores válidos:");
        System.out.println(pago.obtenerIdPago() + " | " + pago.obtenerImporte() + " | " + pago.obtenerCantidadRecibida() + " | " + pago.obtenerCambio());
        System.out.println("\n========== FIN DE PRUEBA DE SETTERS ==========");
    }
}