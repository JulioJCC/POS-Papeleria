package codigoFuente.servicio;

import java.util.List;
import java.util.Map;

import codigoFuente.modelo.Venta;
import codigoFuente.modelo.DetalleVenta;
import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.modelo.descuento.DescuentoArticulo;
import codigoFuente.modelo.descuento.DescuentoCategoria;
import codigoFuente.modelo.descuento.DescuentoVenta;

public class ServicioVenta {
    //métodos de operación
    public double calcularTotalVenta(Venta venta, Map<String, String> categoriasPorArticulo) {
        if (venta == null) {
            return 0;
        }
        List<DetalleVenta> detalles = venta.obtenerDetallesVenta();
        List<Descuento> descuentos = venta.obtenerDescuentos();
        double[] importesDetalles = new double[detalles.size()];
        //Obtener los importes iniciales de cada detalle
        for (int i = 0; i < detalles.size(); i++) {
            importesDetalles[i] = detalles.get(i).obtenerSubtotal();
        }
        //Aplicar descuentos por artículo y categoría
        for (Descuento descuento : descuentos) {
            if (descuento == null || !descuento.obtenerEstaActivoDescuento()) {
                continue;
            }
            if (descuento instanceof DescuentoArticulo) {
                DescuentoArticulo descuentoArticulo = (DescuentoArticulo) descuento;
                for (int i = 0; i < detalles.size(); i++) {
                    if (detalles.get(i).obtenerIdArticulo().equals(descuentoArticulo.obtenerIdArticulo())) {
                        importesDetalles[i] = aplicarDescuento(importesDetalles[i], descuento.obtenerPorcentajeDescuento());
                    }
                }
            } else if (descuento instanceof DescuentoCategoria) {
                DescuentoCategoria descuentoCategoria = (DescuentoCategoria) descuento;
                if (categoriasPorArticulo == null) {
                    continue;
                }
                for (int i = 0; i < detalles.size(); i++) {
                    String idCategoria = categoriasPorArticulo.get(detalles.get(i).obtenerIdArticulo());
                    if (idCategoria != null && idCategoria.equals(descuentoCategoria.obtenerIdCategoria())) {
                        importesDetalles[i] = aplicarDescuento(importesDetalles[i], descuento.obtenerPorcentajeDescuento());
                    }
                }
            }
        }
        //Sumar los importes después de los descuentos por artículo y categoría
        double total = 0;
        for (double importe : importesDetalles) {
            total += importe;
        }
        //Aplicar descuentos sobre la venta completa
        for (Descuento descuento : descuentos) {
            if (descuento != null && descuento.obtenerEstaActivoDescuento() && descuento instanceof DescuentoVenta) {
                total = aplicarDescuento(total, descuento.obtenerPorcentajeDescuento());
            }
        }
        return redondearImporte(total);
    }
    public double calcularTotalDescuentos(Venta venta, Map<String, String> categoriasPorArticulo) {
        if (venta == null) {
            return 0;
        }
        double subtotal = venta.calcularSubtotalVenta();
        double total = calcularTotalVenta(venta, categoriasPorArticulo);
        return redondearImporte(subtotal - total);
    }
    private double aplicarDescuento(double importe, double porcentaje) {
        return importe - (importe * porcentaje / 100);
    }
    private double redondearImporte(double importe) {
        return Math.round(importe * 100.0) / 100.0;
    }
}
