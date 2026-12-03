
package codigoFuente.servicio.consulta;

import codigoFuente.modelo.articulo.Producto;
import codigoFuente.modelo.Insumo;
import codigoFuente.servicio.GestorDatos;

import java.util.ArrayList;
import java.util.List;

public class ServicioConsultaInventario {
    private final GestorDatos gestorDatos;

    public ServicioConsultaInventario(GestorDatos gestorDatos) {
        this.gestorDatos = gestorDatos;
    }

    public List<Producto> obtenerProductosActivos() {
        List<Producto> productosActivos = new ArrayList<>();

        for (Producto producto : gestorDatos.obtenerProductos()) {
            if (producto.obtenerEstaActivoArticulo()) {
                productosActivos.add(producto);
            }
        }

        return productosActivos;
    }

    public List<Insumo> obtenerInsumos() {
        return new ArrayList<>(gestorDatos.obtenerInsumos());
    }
}
