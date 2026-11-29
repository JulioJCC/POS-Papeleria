package codigoFuente.modelo.articulo;

import codigoFuente.modelo.Categoria;

public class Producto extends Articulo {
    private String codigoProducto;
    private int cantidadProducto;
    private Categoria categoriaProducto;

    public Producto(String idArticulo, String nombreArticulo, String descripcionArticulo, double precioArticulo, boolean estaActivoArticulo, String codigoProducto, int cantidadProducto, Categoria categoriaProducto) {
        super(idArticulo, nombreArticulo, descripcionArticulo, precioArticulo, estaActivoArticulo);
        this.codigoProducto = codigoProducto;
        this.cantidadProducto = cantidadProducto;
        this.categoriaProducto = categoriaProducto;
    }

    public String obtenerCodigoProducto() {
        return codigoProducto;
    }
    public int obtenerCantidadProducto() {
        return cantidadProducto;
    }
    public Categoria obtenerCategoriaProducto() {
        return categoriaProducto;
    }
}
