package codigoFuente.modelo;

public class Insumo {
    //Atributos
    private String idInsumo;
    private String nombreInsumo;
    private String descripcionInsumo;
    private double cantidadInsumo;
    private String unidadDeMedidaInsumo;
    private double costoPorUnidadInsumo;
    //Constructor
    public Insumo(String idInsumo, String nombreInsumo, double cantidadInsumo, String unidadDeMedidaInsumo, double costoPorUnidadInsumo) {
        this(idInsumo, nombreInsumo, "Sin descripción", cantidadInsumo, unidadDeMedidaInsumo, costoPorUnidadInsumo);
    }
    public Insumo(String idInsumo, String nombreInsumo, String descripcionInsumo, double cantidadInsumo, String unidadDeMedidaInsumo, double costoPorUnidadInsumo) {
        establecerIdInsumo(idInsumo);
        establecerNombreInsumo(nombreInsumo);
        establecerDescripcionInsumo(descripcionInsumo);
        establecerCantidadInsumo(cantidadInsumo);
        establecerUnidadDeMedidaInsumo(unidadDeMedidaInsumo);
        establecerCostoPorUnidadInsumo(costoPorUnidadInsumo);
    }
    //métodos de acceso
    public String obtenerIdInsumo() {
        return idInsumo;
    }
    public String obtenerNombreInsumo() {
        return nombreInsumo;
    }
    public String obtenerDescripcionInsumo() {
        return descripcionInsumo;
    }
    public double obtenerCantidadInsumo() {
        return cantidadInsumo;
    }
    public String obtenerUnidadDeMedidaInsumo() {
        return unidadDeMedidaInsumo;
    }
    public double obtenerCostoPorUnidadInsumo() {
        return costoPorUnidadInsumo;
    }
    //métodos de asignación
    public void establecerIdInsumo(String idInsumo) {
        this.idInsumo = (idInsumo != null && !idInsumo.trim().isEmpty()) ? idInsumo.trim() : "Sin id";
    }
    public void establecerNombreInsumo(String nombreInsumo) {
        this.nombreInsumo = (nombreInsumo != null && !nombreInsumo.trim().isEmpty()) ? nombreInsumo.trim() : "Sin nombre";
    }
    public void establecerDescripcionInsumo(String descripcionInsumo) {
        this.descripcionInsumo = (descripcionInsumo != null && !descripcionInsumo.trim().isEmpty()) ? descripcionInsumo.trim() : "Sin descripción";
    }
    public void establecerCantidadInsumo(double cantidadInsumo) {
        this.cantidadInsumo = (cantidadInsumo >= 0) ? cantidadInsumo : 0;
    }
    public void establecerUnidadDeMedidaInsumo(String unidadDeMedidaInsumo) {
        this.unidadDeMedidaInsumo = (unidadDeMedidaInsumo != null && !unidadDeMedidaInsumo.trim().isEmpty()) ? unidadDeMedidaInsumo.trim() : "Sin unidad de medida";
    }
    public void establecerCostoPorUnidadInsumo(double costoPorUnidadInsumo) {
        this.costoPorUnidadInsumo = (costoPorUnidadInsumo >= 0) ? costoPorUnidadInsumo : 0;
    }
    //métodos de operación
    public boolean aumentarCantidadInsumo(double cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        establecerCantidadInsumo(cantidadInsumo + cantidad);
        return true;
    }
    public boolean disminuirCantidadInsumo(double cantidad) {
        if (cantidad <= 0 || cantidad > cantidadInsumo) {
            return false;
        }
        establecerCantidadInsumo(cantidadInsumo - cantidad);
        return true;
    }
    public double calcularCostoTotal() {
        return cantidadInsumo * costoPorUnidadInsumo;
    }
}