package codigoFuente.modelo.articulo;

import java.util.Map;
import java.util.HashMap;

public class Servicio extends Articulo {
    //Atributos
    private Map<String, Double> consumoDeInsumo;
    //consumoDeInsumo - Clave: idInsumo, Valor: cantidad usada para realizar el servicio
    //Constructor
    public Servicio(String idArticulo, String nombreArticulo, String descripcionArticulo, double precioArticulo, boolean estaActivoArticulo, Map<String, Double> consumoDeInsumo) {
        super(idArticulo, nombreArticulo, descripcionArticulo, precioArticulo, estaActivoArticulo);
        establecerConsumoDeInsumo(consumoDeInsumo);
    }
    //métodos de acceso
    public Map<String, Double> obtenerConsumoDeInsumo() {
        return Map.copyOf(consumoDeInsumo);
    }
    //métodos de asignación
    public void establecerConsumoDeInsumo(Map<String, Double> consumoDeInsumo) {
        this.consumoDeInsumo = new HashMap<>();
        if (consumoDeInsumo != null) {
            for (Map.Entry<String, Double> insumo : consumoDeInsumo.entrySet()) {
                String idInsumo = insumo.getKey();
                Double cantidad = insumo.getValue();
                String idValidado = (idInsumo != null && !idInsumo.trim().isEmpty()) ? idInsumo.trim() : "Sin id";
                double cantidadValidada = (cantidad != null && cantidad > 0) ? cantidad : 0;
                this.consumoDeInsumo.put(idValidado, cantidadValidada);
            }
        }
    }
    //métodos de operación
    public boolean utilizaInsumo(String idInsumo) {
        return (idInsumo != null && consumoDeInsumo.containsKey(idInsumo.trim()));
    }
    public double obtenerCantidadNecesariaInsumo(String idInsumo) {
        return (utilizaInsumo(idInsumo)) ? consumoDeInsumo.get(idInsumo.trim()) : 0;
    }
    public boolean agregarInsumo(String idInsumo, double cantidad) {
        if (idInsumo == null || idInsumo.trim().isEmpty() || cantidad <= 0) {
            return false;
        }
        consumoDeInsumo.put(idInsumo.trim(), cantidad);
        return true;
    }
    public boolean eliminarInsumo(String idInsumo) {
        if (!utilizaInsumo(idInsumo)) {
            return false;
        }
        consumoDeInsumo.remove(idInsumo.trim());
        return true;
    }
}