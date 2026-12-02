package codigoFuente.modelo.articulo;

import codigoFuente.modelo.Categoria;

public class Producto extends Articulo {
    //Atributos
    private String codigoProducto;
    private int cantidadProducto;
    private Categoria categoriaProducto;
    //Constructor
    public Producto(String idArticulo, String nombreArticulo, String descripcionArticulo, double precioArticulo, boolean estaActivoArticulo, String codigoProducto, int cantidadProducto, Categoria categoriaProducto) {
        super(idArticulo, nombreArticulo, descripcionArticulo, precioArticulo, estaActivoArticulo);
        establecerCodigoProducto(codigoProducto);
        establecerCantidadProducto(cantidadProducto);
        establecerCategoriaProducto(categoriaProducto);
    }
    //métodos de acceso
    public String obtenerCodigoProducto() {
        return codigoProducto;
    }
    public int obtenerCantidadProducto() {
        return cantidadProducto;
    }
    public Categoria obtenerCategoriaProducto() {
        return categoriaProducto;
    }
    //métodos de asignación
    public void establecerCodigoProducto(String codigoProducto) {
        this.codigoProducto = (codigoProducto != null && !codigoProducto.trim().isEmpty()) ? codigoProducto.trim() : "Sin código";
    }
    public void establecerCantidadProducto(int cantidadProducto) {
        this.cantidadProducto = (cantidadProducto >= 0) ? cantidadProducto : 0;
    }
    public void establecerCategoriaProducto(Categoria categoriaProducto) {
        this.categoriaProducto = (categoriaProducto != null) ? categoriaProducto : null;
    }
    //métodos de operación
    public boolean aumentarExistencias(int cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        establecerCantidadProducto(cantidadProducto + cantidad);
        return true;
    }
    public boolean disminuirExistencias(int cantidad) {
        if (cantidad <= 0 || cantidad > cantidadProducto) {
            return false;
        }
        establecerCantidadProducto(cantidadProducto - cantidad);
        return true;
    }
    public boolean hayExistencias(int cantidad) {
        return (cantidad > 0 && cantidadProducto >= cantidad);
    }
}