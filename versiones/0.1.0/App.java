//version 0.1.0

import java.util.List;

import codigoFuente.modelo.Categoria;
import codigoFuente.modelo.Insumo;
import codigoFuente.modelo.articulo.Producto;
import codigoFuente.modelo.articulo.Servicio;
import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.utilidades.DatosPrueba;

public class App {
    public static void main(String[] args) {
        List<Categoria> categorias = DatosPrueba.obtenerCategorias();
        List<Insumo> insumos = DatosPrueba.obtenerInsumos();
        List<Producto> productos = DatosPrueba.obtenerProductos(categorias);
        List<Servicio> servicios = DatosPrueba.obtenerServicios();
        List<Descuento> descuentos = DatosPrueba.obtenerTodosLosDescuentos();
        System.out.println("Categorías: " + categorias.size());
        System.out.println("Insumos: " + insumos.size());
        System.out.println("Productos: " + productos.size());
        System.out.println("Servicios: " + servicios.size());
        System.out.println("Descuentos: " + descuentos.size());
    }
}
