package codigoFuente.modelo;

public class Categoria {
    //Atributos
    private String idCategoria;
    private String nombreCategoria;
    private String descripcionCategoria;
    //Constructor
    public Categoria(String idCategoria, String nombreCategoria, String descripcionCategoria) {
        establecerIdCategoria(idCategoria);
        establecerNombreCategoria(nombreCategoria);
        establecerDescripcionCategoria(descripcionCategoria);
    }
    //métodos de acceso
    public String obtenerIdCategoria() {
        return idCategoria;
    }
    public String obtenerNombreCategoria() {
        return nombreCategoria;
    }
    public String obtenerDescripcionCategoria() {
        return descripcionCategoria;
    }
    //métodos de asignación
    public void establecerIdCategoria(String idCategoria) {
        this.idCategoria = (idCategoria != null && !idCategoria.trim().isEmpty()) ? idCategoria.trim() : "Sin id";
    }
    public void establecerNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = (nombreCategoria != null && !nombreCategoria.trim().isEmpty()) ? nombreCategoria.trim() : "Sin nombre";
    }
    public void establecerDescripcionCategoria(String descripcionCategoria) {
        this.descripcionCategoria = (descripcionCategoria != null && !descripcionCategoria.trim().isEmpty()) ? descripcionCategoria.trim() : "Sin descripción";
    }
}