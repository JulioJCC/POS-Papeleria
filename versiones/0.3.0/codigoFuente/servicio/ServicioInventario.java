package codigoFuente.servicio;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import codigoFuente.modelo.DetalleVenta;
import codigoFuente.modelo.Insumo;
import codigoFuente.modelo.Venta;
import codigoFuente.modelo.articulo.Producto;
import codigoFuente.modelo.articulo.Servicio;

public class ServicioInventario {
    //Atributos
    private Map<String, Producto> productos;
    private Map<String, Servicio> servicios;
    private Map<String, Insumo> insumos;
    private String ultimoError;
    //Constructor
    public ServicioInventario(List<Producto> productos, List<Servicio> servicios, List<Insumo> insumos) {
        this.productos = new HashMap<>();
        this.servicios = new HashMap<>();
        this.insumos = new HashMap<>();
        this.ultimoError = "";
        if (productos != null) {
            for (Producto producto : productos) {
                if (producto != null) {
                    this.productos.put(producto.obtenerIdArticulo(), producto);
                }
            }
        }
        if (servicios != null) {
            for (Servicio servicio : servicios) {
                if (servicio != null) {
                    this.servicios.put(servicio.obtenerIdArticulo(), servicio);
                }
            }
        }
        if (insumos != null) {
            for (Insumo insumo : insumos) {
                if (insumo != null) {
                    this.insumos.put(insumo.obtenerIdInsumo(), insumo);
                }
            }
        }
    }
    //Métodos de acceso
    public String obtenerUltimoError() {
        return ultimoError;
    }
    //Métodos de operación
    public boolean verificarExistencias(Venta venta) {
        ultimoError = "";
        if (venta == null) {
            return establecerError("La venta no existe.");
        }
        if (venta.obtenerDetallesVenta().isEmpty()) {
            return establecerError("La venta no contiene artículos.");
        }
        Map<String, Integer> cantidadesProductos = new HashMap<>();
        Map<String, Double> cantidadesInsumos = new HashMap<>();
        //Identificar productos y servicios vendidos
        for (DetalleVenta detalle : venta.obtenerDetallesVenta()) {
            if (detalle == null || detalle.obtenerCantidad() <= 0) {
                return establecerError("La venta contiene un detalle inválido.");
            }
            String idArticulo = detalle.obtenerIdArticulo();
            if (productos.containsKey(idArticulo)) {
                double cantidad = detalle.obtenerCantidad();
                if (cantidad % 1 != 0) {
                    return establecerError("La cantidad del producto " + idArticulo + " debe ser un número entero.");
                }
                int cantidadProducto = (int) cantidad;
                cantidadesProductos.merge(idArticulo, cantidadProducto, Integer::sum);
            } else if (servicios.containsKey(idArticulo)) {
                Servicio servicio = servicios.get(idArticulo);
                for (Map.Entry<String, Double> consumo : servicio.obtenerConsumoDeInsumo().entrySet()) {
                    String idInsumo = consumo.getKey();
                    double cantidadNecesaria = consumo.getValue() * detalle.obtenerCantidad();
                    cantidadesInsumos.merge(idInsumo, cantidadNecesaria, Double::sum);
                }
            } else {
                return establecerError("No se encontró el artículo con ID: " + idArticulo);
            }
        }
        //Verificar existencias de productos
        for (Map.Entry<String, Integer> producto : cantidadesProductos.entrySet()) {
            Producto articulo = productos.get(producto.getKey());
            if (articulo.obtenerCantidadProducto() < producto.getValue()) {
                return establecerError("Existencias insuficientes del producto: " + articulo.obtenerNombreArticulo());
            }
        }
        //Verificar existencias de insumos
        for (Map.Entry<String, Double> consumo : cantidadesInsumos.entrySet()) {
            Insumo insumo = insumos.get(consumo.getKey());
            if (insumo == null) {
                return establecerError("No se encontró el insumo con ID: " + consumo.getKey());
            }
            if (insumo.obtenerCantidadInsumo() < consumo.getValue()) {
                return establecerError("Existencias insuficientes del insumo: " + insumo.obtenerNombreInsumo());
            }
        }
        return true;
    }
    public boolean descontarExistencias(Venta venta) {
        if (!verificarExistencias(venta)) {
            return false;
        }
        Map<String, Integer> cantidadesProductos = new HashMap<>();
        Map<String, Double> cantidadesInsumos = new HashMap<>();
        //Calcular las cantidades que se descontarán
        for (DetalleVenta detalle : venta.obtenerDetallesVenta()) {
            String idArticulo = detalle.obtenerIdArticulo();
            if (productos.containsKey(idArticulo)) {
                cantidadesProductos.merge(idArticulo, (int) detalle.obtenerCantidad(), Integer::sum);
            } else {
                Servicio servicio = servicios.get(idArticulo);
                for (Map.Entry<String, Double> consumo : servicio.obtenerConsumoDeInsumo().entrySet()) {
                    double cantidadNecesaria = consumo.getValue() * detalle.obtenerCantidad();
                    cantidadesInsumos.merge(consumo.getKey(), cantidadNecesaria, Double::sum);
                }
            }
        }
        //Descontar existencias de productos
        for (Map.Entry<String, Integer> producto : cantidadesProductos.entrySet()) {
            Producto articulo = productos.get(producto.getKey());
            articulo.establecerCantidadProducto(articulo.obtenerCantidadProducto() - producto.getValue());
        }
        //Descontar existencias de insumos
        for (Map.Entry<String, Double> consumo : cantidadesInsumos.entrySet()) {
            Insumo insumo = insumos.get(consumo.getKey());
            insumo.establecerCantidadInsumo(insumo.obtenerCantidadInsumo() - consumo.getValue());
        }
        ultimoError = "";
        return true;
    }
    private boolean establecerError(String mensaje) {
        ultimoError = mensaje;
        return false;
    }
}
