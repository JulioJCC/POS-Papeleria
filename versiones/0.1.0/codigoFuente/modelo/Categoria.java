package codigoFuente.modelo;

public class Categoria {
    private String idCategoria;
    private String nombreCategoria;
    private String descripcionCategoria;

    public Categoria(String idCategoria, String nombreCategoria, String descripcionCategoria) {
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
        this.descripcionCategoria = descripcionCategoria;
    }

    public String getIdCategoria() {
        return idCategoria;
    }
    public String getNombreCategoria() {
        return nombreCategoria;
    }
    public String getDescripcionCategoria() {
        return descripcionCategoria;
    }
}
