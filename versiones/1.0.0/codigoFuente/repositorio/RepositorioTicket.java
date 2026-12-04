package codigoFuente.repositorio;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import codigoFuente.modelo.DetalleVenta;
import codigoFuente.modelo.Ticket;
import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.modelo.descuento.DescuentoArticulo;
import codigoFuente.modelo.descuento.DescuentoCategoria;
import codigoFuente.modelo.descuento.DescuentoVenta;
import codigoFuente.modelo.pago.Pago;
import codigoFuente.modelo.pago.PagoEfectivo;
import codigoFuente.modelo.pago.PagoTarjeta;
import codigoFuente.modelo.pago.PagoTransferencia;
import codigoFuente.excepcion.repositorio.ExcepcionLecturaRepositorio;
import codigoFuente.excepcion.ExcepcionTicket;
import codigoFuente.excepcion.repositorio.ExcepcionEscrituraRepositorio;
import codigoFuente.excepcion.repositorio.ExcepcionFormatoRepositorio;

public class RepositorioTicket {
    private final Path rutaArchivo;
    public RepositorioTicket() {
        this("datos/tickets.json");
    }
    public RepositorioTicket(String rutaArchivo) {
        this.rutaArchivo = Path.of(rutaArchivo);
    }
    public void guardarTickets(List<Ticket> tickets) throws ExcepcionEscrituraRepositorio, ExcepcionFormatoRepositorio {
        if (tickets == null) {
            throw new ExcepcionFormatoRepositorio("La lista de tickets no puede ser nula.");
        }
        StringBuilder json = new StringBuilder("[");
        try {
            for (int i = 0; i < tickets.size(); i++) {
                Ticket ticket = tickets.get(i);
                if (ticket == null) {
                    throw new ExcepcionFormatoRepositorio("La lista contiene un ticket nulo.");
                }
                if (i > 0) {
                    json.append(",");
                }
                json.append("{");
                agregarPropiedadTexto(json, "idVenta", ticket.obtenerIdVenta(), true);
                agregarPropiedadTexto(json, "fechaVenta", ticket.obtenerFechaVenta(), false);
                json.append(",\"detallesVenta\":[");
                List<DetalleVenta> detalles = ticket.obtenerDetallesVenta();
                for (int j = 0; j < detalles.size(); j++) {
                    if (j > 0) {
                        json.append(",");
                    }
                    DetalleVenta detalle = detalles.get(j);
                    json.append("{");
                    agregarPropiedadTexto(json, "idDetalleVenta", detalle.obtenerIdDetalleVenta(), true);
                    agregarPropiedadTexto(json, "idArticulo", detalle.obtenerIdArticulo(), false);
                    agregarPropiedadTexto(json, "nombreArticulo", detalle.obtenerNombreArticulo(), false);
                    json.append(",\"cantidad\":").append(detalle.obtenerCantidad());
                    json.append(",\"precioUnitario\":").append(detalle.obtenerPrecioUnitario());
                    json.append(",\"subtotal\":").append(detalle.obtenerSubtotal());
                    json.append("}");
                }
                json.append("],\"descuentos\":[");
                List<Descuento> descuentos = ticket.obtenerDescuentos();
                for (int j = 0; j < descuentos.size(); j++) {
                    if (j > 0) {
                        json.append(",");
                    }
                    json.append(objetoDescuento(descuentos.get(j)));
                }
                json.append("],\"pago\":");
                json.append(objetoPago(ticket.obtenerPago()));
                json.append("}");
            }
        } catch (ExcepcionTicket e) {
            throw new ExcepcionFormatoRepositorio("No fue posible preparar los datos del ticket para guardarlos: " + e.getMessage(), e);
        }
        json.append("]");
        try {
            Path directorio = rutaArchivo.getParent();
            if (directorio != null) {
                Files.createDirectories(directorio);
            }
            Files.writeString(rutaArchivo, json.toString(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new ExcepcionEscrituraRepositorio("No fue posible guardar los tickets.", e);
        }
    }
    public List<Ticket> cargarTickets() throws ExcepcionLecturaRepositorio, ExcepcionEscrituraRepositorio, ExcepcionFormatoRepositorio {
        if (!Files.exists(rutaArchivo)) {
            try {
                Path directorio = rutaArchivo.getParent();
                if (directorio != null) {
                    Files.createDirectories(directorio);
                }
                Files.writeString(rutaArchivo, "[]", StandardCharsets.UTF_8);
            } catch (IOException e) {
                throw new ExcepcionEscrituraRepositorio("No fue posible crear el archivo de tickets.", e);
            }
            return new ArrayList<>();
        }
        String contenido;
        try {
            contenido = Files.readString(rutaArchivo, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new ExcepcionLecturaRepositorio("No fue posible leer el archivo de tickets.", e);
        }
        Object datos = new AnalizadorJson(contenido).analizar();
        if (!(datos instanceof List<?>)) {
            throw new ExcepcionFormatoRepositorio("El archivo de tickets no contiene una lista JSON válida.");
        }
        List<Ticket> tickets = new ArrayList<>();
        for (Object elemento : (List<?>) datos) {
            Map<String, Object> objeto = convertirObjeto(elemento);
            String idVenta = obtenerTexto(objeto, "idVenta");
            String fechaVenta = obtenerTexto(objeto, "fechaVenta");
            List<DetalleVenta> detalles = cargarDetalles(objeto.get("detallesVenta"));
            List<Descuento> descuentos = cargarDescuentos(objeto.get("descuentos"));
            Pago pago = cargarPago(objeto.get("pago"));
            try {
                tickets.add(new Ticket(idVenta, fechaVenta, detalles, descuentos, pago));
            } catch (ExcepcionTicket e) {
                throw new ExcepcionFormatoRepositorio("Los datos de un ticket no son válidos: " + e.getMessage(), e);
            }
        }
        return tickets;
    }
    public String objetoDescuento(Descuento descuento) throws ExcepcionFormatoRepositorio {
        if (descuento == null) {
            throw new ExcepcionFormatoRepositorio("No se puede guardar un descuento nulo.");
        }
        StringBuilder json = new StringBuilder("{");
        String tipo;
        if (descuento instanceof DescuentoArticulo) {
            tipo = "articulo";
        } else if (descuento instanceof DescuentoCategoria) {
            tipo = "categoria";
        } else if (descuento instanceof DescuentoVenta) {
            tipo = "venta";
        } else {
            throw new ExcepcionFormatoRepositorio("Tipo de descuento no compatible.");
        }
        agregarPropiedadTexto(json, "tipoDescuento", tipo, true);
        agregarPropiedadTexto(json, "idDescuento", descuento.obtenerIdDescuento(), false);
        agregarPropiedadTexto(json, "nombreDescuento", descuento.obtenerNombreDescuento(), false);
        agregarPropiedadTexto(json, "descripcionDescuento", descuento.obtenerDescripcionDescuento(), false);
        json.append(",\"porcentajeDescuento\":").append(descuento.obtenerPorcentajeDescuento());
        json.append(",\"estaActivoDescuento\":").append(descuento.obtenerEstaActivoDescuento());
        if (descuento instanceof DescuentoArticulo) {
            DescuentoArticulo d = (DescuentoArticulo) descuento;
            agregarPropiedadTexto(json, "idArticulo", d.obtenerIdArticulo(), false);
        } else if (descuento instanceof DescuentoCategoria) {
            DescuentoCategoria d = (DescuentoCategoria) descuento;
            agregarPropiedadTexto(json, "idCategoria", d.obtenerIdCategoria(), false);
        }
        json.append("}");
        return json.toString();
    }
    public List<Descuento> cargarDescuentos(Object datos) throws ExcepcionFormatoRepositorio {
        if (!(datos instanceof List<?>)) {
            throw new ExcepcionFormatoRepositorio("La lista de descuentos del ticket no es válida.");
        }
        List<Descuento> descuentos = new ArrayList<>();
        for (Object elemento : (List<?>) datos) {
            Map<String, Object> objeto = convertirObjeto(elemento);
            String tipo = obtenerTexto(objeto, "tipoDescuento");
            String id = obtenerTexto(objeto, "idDescuento");
            String nombre = obtenerTexto(objeto, "nombreDescuento");
            String descripcion = obtenerTexto(objeto, "descripcionDescuento");
            double porcentaje = obtenerNumero(objeto, "porcentajeDescuento");
            boolean activo = obtenerBooleano(objeto, "estaActivoDescuento");
            switch (tipo) {
                case "articulo":
                    descuentos.add(new DescuentoArticulo(id, nombre, descripcion, porcentaje, activo, obtenerTexto(objeto, "idArticulo")));
                    break;
                case "categoria":
                    descuentos.add(new DescuentoCategoria(id, nombre, descripcion, porcentaje, activo, obtenerTexto(objeto, "idCategoria")));
                    break;
                case "venta":
                    descuentos.add(new DescuentoVenta(id, nombre, descripcion, porcentaje, activo));
                    break;
                default:
                    throw new ExcepcionFormatoRepositorio("Tipo de descuento desconocido: " + tipo);
            }
        }
        return descuentos;
    }
    public String objetoPago(Pago pago) throws ExcepcionFormatoRepositorio {
        if (pago == null) {
            throw new ExcepcionFormatoRepositorio("No se puede guardar un pago nulo.");
        }
        StringBuilder json = new StringBuilder("{");
        String tipo;
        if (pago instanceof PagoEfectivo) {
            tipo = "efectivo";
        } else if (pago instanceof PagoTarjeta) {
            tipo = "tarjeta";
        } else if (pago instanceof PagoTransferencia) {
            tipo = "transferencia";
        } else {
            throw new ExcepcionFormatoRepositorio("Tipo de pago no compatible.");
        }
        agregarPropiedadTexto(json, "tipoPago", tipo, true);
        agregarPropiedadTexto(json, "idPago", pago.obtenerIdPago(), false);
        json.append(",\"importe\":").append(pago.obtenerImporte());
        if (pago instanceof PagoEfectivo) {
            PagoEfectivo p = (PagoEfectivo) pago;
            json.append(",\"cantidadRecibida\":").append(p.obtenerCantidadRecibida());
            json.append(",\"cambio\":").append(p.obtenerCambio());
        } else if (pago instanceof PagoTarjeta) {
            PagoTarjeta p = (PagoTarjeta) pago;
            agregarPropiedadTexto(json, "numeroDeTarjeta", enmascararNumeroTarjeta(p.obtenerNumeroDeTarjeta()), false);
        } else if (pago instanceof PagoTransferencia) {
            PagoTransferencia p = (PagoTransferencia) pago;
            agregarPropiedadTexto(json, "numeroReferencia", p.obtenerNumeroReferencia(), false);
        }
        json.append("}");
        return json.toString();
    }
    public Pago cargarPago(Object datos) throws ExcepcionFormatoRepositorio {
        Map<String, Object> objeto = convertirObjeto(datos);
        String tipo = obtenerTexto(objeto, "tipoPago");
        String id = obtenerTexto(objeto, "idPago");
        double importe = obtenerNumero(objeto, "importe");
        switch (tipo) {
            case "efectivo":
                return new PagoEfectivo(id, importe, obtenerNumero(objeto, "cantidadRecibida"), obtenerNumero(objeto, "cambio"));
            case "tarjeta":
                return new PagoTarjeta(id, importe, obtenerTexto(objeto, "numeroDeTarjeta"));
            case "transferencia":
                return new PagoTransferencia(id, importe, obtenerTexto(objeto, "numeroReferencia"));
            default:
                throw new ExcepcionFormatoRepositorio("Tipo de pago desconocido: " + tipo);
        }
    }
    public List<DetalleVenta> cargarDetalles(Object datos) throws ExcepcionFormatoRepositorio {
        if (!(datos instanceof List<?>)) {
            throw new ExcepcionFormatoRepositorio("La lista de detalles del ticket no es válida.");
        }
        List<DetalleVenta> detalles = new ArrayList<>();
        for (Object elemento : (List<?>) datos) {
            Map<String, Object> objeto = convertirObjeto(elemento);
            detalles.add(new DetalleVenta(obtenerTexto(objeto, "idDetalleVenta"), obtenerTexto(objeto, "idArticulo"), obtenerTexto(objeto, "nombreArticulo"), obtenerNumero(objeto, "cantidad"), obtenerNumero(objeto, "precioUnitario")));
        }
        return detalles;
    }
    public void agregarPropiedadTexto(StringBuilder json, String clave, String valor, boolean primera) {
        if (!primera) {
            json.append(",");
        }
        json.append("\"").append(escaparJson(clave)).append("\":");
        json.append("\"").append(escaparJson(valor)).append("\"");
    }
    public String escaparJson(String texto) {
        if (texto == null) {
            return "";
        }
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            switch (c) {
                case '"': resultado.append("\\\""); break;
                case '\\': resultado.append("\\\\"); break;
                case '\b': resultado.append("\\b"); break;
                case '\f': resultado.append("\\f"); break;
                case '\n': resultado.append("\\n"); break;
                case '\r': resultado.append("\\r"); break;
                case '\t': resultado.append("\\t"); break;
                default:
                    if (c < 0x20) {
                        resultado.append(String.format("\\u%04x", (int) c));
                    } else {
                        resultado.append(c);
                    }
            }
        }
        return resultado.toString();
    }
    public String enmascararNumeroTarjeta(String numero) {
        if (numero == null) {
            return "Sin número";
        }
        String digitos = numero.replaceAll("[^0-9]", "");
        if (digitos.isEmpty()) {
            return "Sin número";
        }
        String ultimos = digitos.substring(Math.max(0, digitos.length() - 4));
        return "**** **** **** " + ultimos;
    }
    public Map<String, Object> convertirObjeto(Object datos) throws ExcepcionFormatoRepositorio {
        if (!(datos instanceof Map<?, ?>)) {
            throw new ExcepcionFormatoRepositorio("Se esperaba un objeto JSON.");
        }
        Map<String, Object> resultado = new LinkedHashMap<>();
        for (Map.Entry<?, ?> entrada : ((Map<?, ?>) datos).entrySet()) {
            if (!(entrada.getKey() instanceof String)) {
                throw new ExcepcionFormatoRepositorio("Clave JSON no válida.");
            }
            resultado.put((String) entrada.getKey(), entrada.getValue());
        }
        return resultado;
    }
    public String obtenerTexto(Map<String, Object> objeto, String clave) throws ExcepcionFormatoRepositorio {
        Object valor = objeto.get(clave);
        if (!(valor instanceof String)) {
            throw new ExcepcionFormatoRepositorio("La propiedad '" + clave + "' no contiene un texto válido.");
        }
        return (String) valor;
    }
    public double obtenerNumero(Map<String, Object> objeto, String clave) throws ExcepcionFormatoRepositorio {
        Object valor = objeto.get(clave);
        if (!(valor instanceof Number)) {
            throw new ExcepcionFormatoRepositorio("La propiedad '" + clave + "' no contiene un número válido.");
        }
        double numero = ((Number) valor).doubleValue();
        if (!Double.isFinite(numero)) {
            throw new ExcepcionFormatoRepositorio("La propiedad '" + clave + "' contiene un número no válido.");
        }
        return numero;
    }
    public boolean obtenerBooleano(Map<String, Object> objeto, String clave) throws ExcepcionFormatoRepositorio {
        Object valor = objeto.get(clave);
        if (!(valor instanceof Boolean)) {
            throw new ExcepcionFormatoRepositorio("La propiedad '" + clave + "' no contiene un booleano válido.");
        }
        return (Boolean) valor;
    }
    public static class AnalizadorJson {
        private final String texto;
        private int posicion;
        public AnalizadorJson(String texto) {
            this.texto = texto;
        }
        public Object analizar() throws ExcepcionFormatoRepositorio {
            Object resultado = analizarValor();
            omitirEspacios();
            if (posicion != texto.length()) {
                throw new ExcepcionFormatoRepositorio("El archivo JSON contiene caracteres inesperados.");
            }
            return resultado;
        }
        private Object analizarValor() throws ExcepcionFormatoRepositorio {
            omitirEspacios();
            if (posicion >= texto.length()) {
                throw new ExcepcionFormatoRepositorio("El archivo JSON está incompleto.");
            }
            char c = texto.charAt(posicion);
            if (c == '{') return analizarObjeto();
            if (c == '[') return analizarLista();
            if (c == '"') return analizarTexto();
            if (c == 't' || c == 'f') return analizarBooleano();
            if (c == 'n') return analizarNulo();
            if (c == '-' || Character.isDigit(c)) return analizarNumero();
            throw new ExcepcionFormatoRepositorio("Valor JSON no válido en la posición " + posicion);
        }
        private Map<String, Object> analizarObjeto() throws ExcepcionFormatoRepositorio {
            Map<String, Object> objeto = new LinkedHashMap<>();
            posicion++;
            omitirEspacios();
            if (consumir('}')) return objeto;
            while (true) {
                omitirEspacios();
                if (posicion >= texto.length() || texto.charAt(posicion) != '"') {
                    throw new ExcepcionFormatoRepositorio("Se esperaba una clave JSON.");
                }
                String clave = analizarTexto();
                omitirEspacios();
                exigir(':');
                Object valor = analizarValor();
                objeto.put(clave, valor);
                omitirEspacios();
                if (consumir('}')) return objeto;
                exigir(',');
            }
        }
        private List<Object> analizarLista() throws ExcepcionFormatoRepositorio {
            List<Object> lista = new ArrayList<>();
            posicion++;
            omitirEspacios();
            if (consumir(']')) return lista;
            while (true) {
                lista.add(analizarValor());
                omitirEspacios();
                if (consumir(']')) return lista;
                exigir(',');
            }
        }
        private String analizarTexto() throws ExcepcionFormatoRepositorio {
            exigir('"');
            StringBuilder resultado = new StringBuilder();
            while (posicion < texto.length()) {
                char c = texto.charAt(posicion++);
                if (c == '"') return resultado.toString();
                if (c == '\\') {
                    if (posicion >= texto.length()) {
                        throw new ExcepcionFormatoRepositorio("Cadena JSON incompleta.");
                    }
                    char escape = texto.charAt(posicion++);
                    switch (escape) {
                        case '"': resultado.append('"'); break;
                        case '\\': resultado.append('\\'); break;
                        case '/': resultado.append('/'); break;
                        case 'b': resultado.append('\b'); break;
                        case 'f': resultado.append('\f'); break;
                        case 'n': resultado.append('\n'); break;
                        case 'r': resultado.append('\r'); break;
                        case 't': resultado.append('\t'); break;
                        case 'u':
                            if (posicion + 4 > texto.length()) {
                                throw new ExcepcionFormatoRepositorio("Secuencia Unicode incompleta.");
                            }
                            try {
                                resultado.append((char) Integer.parseInt(texto.substring(posicion, posicion + 4), 16));
                            } catch (NumberFormatException e) {
                                throw new ExcepcionFormatoRepositorio("Secuencia Unicode no válida.");
                            }
                            posicion += 4;
                            break;
                        default:
                            throw new ExcepcionFormatoRepositorio("Secuencia de escape JSON no válida.");
                    }
                } else {
                    if (c < 0x20) {
                        throw new ExcepcionFormatoRepositorio("Carácter de control no válido en una cadena JSON.");
                    }
                    resultado.append(c);
                }
            }
            throw new ExcepcionFormatoRepositorio("Cadena JSON sin cerrar.");
        }
        private Number analizarNumero() throws ExcepcionFormatoRepositorio {
            int inicio = posicion;
            consumir('-');
            if (consumir('0')) {
                // El cero no puede ir seguido de otros dígitos enteros.
            } else {
                exigirDigitos();
            }
            if (consumir('.')) {
                exigirDigitos();
            }
            if (consumir('e') || consumir('E')) {
                if (!consumir('+')) consumir('-');
                exigirDigitos();
            }
            try {
                double numero = Double.parseDouble(texto.substring(inicio, posicion));
                if (!Double.isFinite(numero)) {
                    throw new NumberFormatException();
                }
                return numero;
            } catch (NumberFormatException e) {
                throw new ExcepcionFormatoRepositorio("Número JSON no válido.");
            }
        }
        private void exigirDigitos() throws ExcepcionFormatoRepositorio {
            int inicio = posicion;
            while (posicion < texto.length() && Character.isDigit(texto.charAt(posicion))) {
                posicion++;
            }
            if (inicio == posicion) {
                throw new ExcepcionFormatoRepositorio("Se esperaba un dígito.");
            }
        }
        private Boolean analizarBooleano() throws ExcepcionFormatoRepositorio {
            if (texto.startsWith("true", posicion)) {
                posicion += 4;
                return true;
            }
            if (texto.startsWith("false", posicion)) {
                posicion += 5;
                return false;
            }
            throw new ExcepcionFormatoRepositorio("Booleano JSON no válido.");
        }
        private Object analizarNulo() throws ExcepcionFormatoRepositorio {
            if (!texto.startsWith("null", posicion)) {
                throw new ExcepcionFormatoRepositorio("Valor nulo JSON no válido.");
            }
            posicion += 4;
            return null;
        }
        private void omitirEspacios() {
            while (posicion < texto.length() && Character.isWhitespace(texto.charAt(posicion))) {
                posicion++;
            }
        }
        private boolean consumir(char esperado) {
            if (posicion < texto.length() && texto.charAt(posicion) == esperado) {
                posicion++;
                return true;
            }
            return false;
        }
        private void exigir(char esperado) throws ExcepcionFormatoRepositorio {
            if (!consumir(esperado)) {
                throw new ExcepcionFormatoRepositorio("Se esperaba '" + esperado + "' en la posición " + posicion);
            }
        }
    }
}
