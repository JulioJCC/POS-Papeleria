package codigoFuente.servicio.consulta;

import java.util.ArrayList;
import java.util.List;

import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.servicio.GestorDatos;

public class DescuentoConsultaEstado {
    private final GestorDatos gestorDatos;

    public DescuentoConsultaEstado(GestorDatos gestorDatos) {
        this.gestorDatos = gestorDatos;
    }

    public List<Descuento> obtenerDescuentosActivos() {
        List<Descuento> descuentosActivos = new ArrayList<>();
        for (Descuento descuento : gestorDatos.obtenerDescuentos()) {
            if (descuento != null && descuento.obtenerEstaActivoDescuento()) {
                descuentosActivos.add(descuento);
            }
        }
        return descuentosActivos;
    }

    public List<Descuento> obtenerDescuentosInactivos() {
        List<Descuento> descuentosInactivos = new ArrayList<>();
        for (Descuento descuento : gestorDatos.obtenerDescuentos()) {
            if (descuento != null && !descuento.obtenerEstaActivoDescuento()) {
                descuentosInactivos.add(descuento);
            }
        }
        return descuentosInactivos;
    }

    public boolean estaActivo(String idDescuento) {
        if (idDescuento == null || idDescuento.trim().isEmpty()) {
            return false;
        }
        for (Descuento descuento : gestorDatos.obtenerDescuentos()) {
            if (descuento != null &&
                descuento.obtenerIdDescuento().equals(idDescuento.trim())) {
                return descuento.obtenerEstaActivoDescuento();
            }
        }
        return false;
    }
}
