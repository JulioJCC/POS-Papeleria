package codigoFuente.modelo;

public class Insumo {
    private String idInsumo;
    private String nombreInsumo;
    private double cantidadInsumo;
    private String unidadDeMedidaInsumo;
    private double costoPorUnidadInsumo;

    public Insumo(String idInsumo, String nombreInsumo, double cantidadInsumo, String unidadDeMedidaInsumo, double costoPorUnidadInsumo) {
        this.idInsumo = idInsumo;
        this.nombreInsumo = nombreInsumo;
        this.cantidadInsumo = cantidadInsumo;
        this.unidadDeMedidaInsumo = unidadDeMedidaInsumo;
        this.costoPorUnidadInsumo = costoPorUnidadInsumo;
    }

    public String obtenerIdInsumo() {
        return idInsumo;
    }
    public String obtenerNombreInsumo() {
        return nombreInsumo;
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
}
