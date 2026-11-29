package codigoFuente.modelo.articulo;

import java.util.Map;
import java.util.HashMap;

public class Servicio extends Articulo {
    private Map<String, Double> consumoDeInsumo; // Clave: idInsumo, Valor: cantidad usada para realizar el servicio

    public Servicio(String idArticulo, String nombreArticulo, String descripcionArticulo, double precio, boolean estaActivoArticulo, Map<String, Double> consumoDeInsumo) {
        super(idArticulo, nombreArticulo, descripcionArticulo, precio, estaActivoArticulo);
        this.consumoDeInsumo = new HashMap<>(consumoDeInsumo);
    }

    public Map<String, Double> obtenerconsumoDeInsumo() {
        return new HashMap<>(consumoDeInsumo);
    }
}
