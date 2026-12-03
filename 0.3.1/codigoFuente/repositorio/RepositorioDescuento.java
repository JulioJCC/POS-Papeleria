
package codigoFuente.repositorio;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.modelo.descuento.DescuentoArticulo;
import codigoFuente.modelo.descuento.DescuentoCategoria;
import codigoFuente.modelo.descuento.DescuentoVenta;
import codigoFuente.excepcion.repositorio.ExcepcionLecturaRepositorio;
import codigoFuente.excepcion.repositorio.ExcepcionEscrituraRepositorio;
import codigoFuente.excepcion.repositorio.ExcepcionFormatoRepositorio;

public class RepositorioDescuento {
    private final Path rutaArchivo;
    public RepositorioDescuento() {
        this("datos/descuentos.json");
    }
    public RepositorioDescuento(String rutaArchivo) {
        this.rutaArchivo = Paths.get(rutaArchivo);
    }
    public void guardarDescuentos(List<Descuento> descuentos) throws ExcepcionEscrituraRepositorio, ExcepcionFormatoRepositorio {
        StringBuilder json = new StringBuilder();
        json.append("[\n");
        for (int i = 0; i < descuentos.size(); i++) {
            Descuento descuento = descuentos.get(i);
            json.append("    {\n");
            json.append("        \"tipoDescuento\": \"").append(obtenerTipoDescuento(descuento)).append("\",\n");
            json.append("        \"idDescuento\": \"").append(escaparJson(descuento.obtenerIdDescuento())).append("\",\n");
            json.append("        \"nombreDescuento\": \"").append(escaparJson(descuento.obtenerNombreDescuento())).append("\",\n");
            json.append("        \"descripcionDescuento\": \"").append(escaparJson(descuento.obtenerDescripcionDescuento())).append("\",\n");
            json.append("        \"porcentajeDescuento\": ").append(descuento.obtenerPorcentajeDescuento()).append(",\n");
            json.append("        \"estaActivoDescuento\": ").append(descuento.obtenerEstaActivoDescuento());
            if (descuento instanceof DescuentoArticulo descuentoArticulo) {
                json.append(",\n        \"idArticulo\": \"").append(escaparJson(descuentoArticulo.obtenerIdArticulo())).append("\"");
            } else if (descuento instanceof DescuentoCategoria descuentoCategoria) {
                json.append(",\n        \"idCategoria\": \"").append(escaparJson(descuentoCategoria.obtenerIdCategoria())).append("\"");
            }
            json.append("\n    }");
            if (i < descuentos.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        json.append("]");
        try {
            Path directorio = rutaArchivo.getParent();
            if (directorio != null) {
                Files.createDirectories(directorio);
            }
            Files.writeString(rutaArchivo, json.toString(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new ExcepcionEscrituraRepositorio("No fue posible guardar los descuentos en el archivo " + rutaArchivo + ".", e);
        }
    }
    public List<Descuento> cargarDescuentos() throws ExcepcionLecturaRepositorio, ExcepcionEscrituraRepositorio, ExcepcionFormatoRepositorio {
        List<Descuento> descuentos = new ArrayList<>();
        if (Files.notExists(rutaArchivo)) {
            guardarDescuentos(descuentos);
            return descuentos;
        }
        String json;
        try {
            json = Files.readString(rutaArchivo, StandardCharsets.UTF_8).trim();
        } catch (IOException e) {
            throw new ExcepcionLecturaRepositorio("No fue posible leer los descuentos del archivo " + rutaArchivo + ".", e);
        }
        if (json.isEmpty() || json.equals("[]")) {
            return descuentos;
        }
        if (!json.startsWith("[") || !json.endsWith("]")) {
            throw new ExcepcionFormatoRepositorio("El archivo de descuentos no contiene un arreglo JSON válido.");
        }
        List<String> objetos = extraerObjetos(json);
        for (String objeto : objetos) {
            String tipo = obtenerValor(objeto, "tipoDescuento");
            String id = obtenerValor(objeto, "idDescuento");
            String nombre = obtenerValor(objeto, "nombreDescuento");
            String descripcion = obtenerValor(objeto, "descripcionDescuento");
            double porcentaje = obtenerNumero(objeto, "porcentajeDescuento");
            boolean activo = obtenerBooleano(objeto, "estaActivoDescuento");
            if (tipo == null || id == null || nombre == null || descripcion == null) {
                throw new ExcepcionFormatoRepositorio("Hay un descuento con información incompleta en el archivo " + rutaArchivo + ".");
            }
            switch (tipo) {
                case "articulo":
                    String idArticulo = obtenerValor(objeto, "idArticulo");
                    if (idArticulo == null) {
                        throw new ExcepcionFormatoRepositorio("Falta el identificador del artículo en el descuento " + id + ".");
                    }
                    descuentos.add(new DescuentoArticulo(id, nombre, descripcion, porcentaje, activo, idArticulo));
                    break;
                case "categoria":
                    String idCategoria = obtenerValor(objeto, "idCategoria");
                    if (idCategoria == null) {
                        throw new ExcepcionFormatoRepositorio("Falta el identificador de la categoría en el descuento " + id + ".");
                    }
                    descuentos.add(new DescuentoCategoria(id, nombre, descripcion, porcentaje, activo, idCategoria));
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
    private String obtenerTipoDescuento(Descuento descuento) throws ExcepcionFormatoRepositorio {
        if (descuento instanceof DescuentoArticulo) {
            return "articulo";
        }
        if (descuento instanceof DescuentoCategoria) {
            return "categoria";
        }
        if (descuento instanceof DescuentoVenta) {
            return "venta";
        }
        throw new ExcepcionFormatoRepositorio("No se reconoce el tipo de descuento: " + descuento.getClass().getName());
    }
    private List<String> extraerObjetos(String json) throws ExcepcionFormatoRepositorio {
        List<String> objetos = new ArrayList<>();
        boolean dentroDeCadena = false;
        boolean escape = false;
        int profundidad = 0;
        int inicio = -1;
        for (int i = 0; i < json.length(); i++) {
            char caracter = json.charAt(i);
            if (dentroDeCadena) {
                if (escape) {
                    escape = false;
                } else if (caracter == '\\') {
                    escape = true;
                } else if (caracter == '"') {
                    dentroDeCadena = false;
                }
                continue;
            }
            if (caracter == '"') {
                dentroDeCadena = true;
            } else if (caracter == '{') {
                if (profundidad == 0) {
                    inicio = i;
                }
                profundidad++;
            } else if (caracter == '}') {
                profundidad--;
                if (profundidad < 0) {
                    throw new ExcepcionFormatoRepositorio("El JSON de descuentos contiene llaves incorrectas.");
                }
                if (profundidad == 0 && inicio >= 0) {
                    objetos.add(json.substring(inicio, i + 1));
                    inicio = -1;
                }
            }
        }
        if (dentroDeCadena || profundidad != 0) {
            throw new ExcepcionFormatoRepositorio("El JSON de descuentos está incompleto o contiene errores.");
        }
        return objetos;
    }
    private String obtenerValor(String objeto, String propiedad) throws ExcepcionFormatoRepositorio {
        String busqueda = "\"" + propiedad + "\"";
        int posicion = objeto.indexOf(busqueda);
        if (posicion < 0) {
            return null;
        }
        int dosPuntos = objeto.indexOf(':', posicion + busqueda.length());
        if (dosPuntos < 0) {
            throw new ExcepcionFormatoRepositorio("Falta el separador de la propiedad " + propiedad + ".");
        }
        int inicio = dosPuntos + 1;
        while (inicio < objeto.length() && Character.isWhitespace(objeto.charAt(inicio))) {
            inicio++;
        }
        if (inicio >= objeto.length() || objeto.charAt(inicio) != '"') {
            throw new ExcepcionFormatoRepositorio("El valor de " + propiedad + " debe ser una cadena.");
        }
        StringBuilder valor = new StringBuilder();
        boolean escape = false;
        for (int i = inicio + 1; i < objeto.length(); i++) {
            char caracter = objeto.charAt(i);
            if (escape) {
                switch (caracter) {
                    case '"': valor.append('"'); break;
                    case '\\': valor.append('\\'); break;
                    case '/': valor.append('/'); break;
                    case 'b': valor.append('\b'); break;
                    case 'f': valor.append('\f'); break;
                    case 'n': valor.append('\n'); break;
                    case 'r': valor.append('\r'); break;
                    case 't': valor.append('\t'); break;
                    default: throw new ExcepcionFormatoRepositorio("Secuencia de escape no válida en " + propiedad + ".");
                }
                escape = false;
            } else if (caracter == '\\') {
                escape = true;
            } else if (caracter == '"') {
                return valor.toString();
            } else {
                valor.append(caracter);
            }
        }
        throw new ExcepcionFormatoRepositorio("La cadena de " + propiedad + " no está cerrada correctamente.");
    }
    private String obtenerToken(String objeto, String propiedad) throws ExcepcionFormatoRepositorio {
        String busqueda = "\"" + propiedad + "\"";
        int posicion = objeto.indexOf(busqueda);
        if (posicion < 0) {
            throw new ExcepcionFormatoRepositorio("No se encontró la propiedad " + propiedad + ".");
        }
        int dosPuntos = objeto.indexOf(':', posicion + busqueda.length());
        if (dosPuntos < 0) {
            throw new ExcepcionFormatoRepositorio("Falta el separador de la propiedad " + propiedad + ".");
        }
        int inicio = dosPuntos + 1;
        while (inicio < objeto.length() && Character.isWhitespace(objeto.charAt(inicio))) {
            inicio++;
        }
        int fin = inicio;
        while (fin < objeto.length()) {
            char caracter = objeto.charAt(fin);
            if (Character.isDigit(caracter) || caracter == '-' || caracter == '+' || caracter == '.' || caracter == 'e' || caracter == 'E') {
                fin++;
            } else {
                break;
            }
        }
        if (inicio == fin) {
            throw new ExcepcionFormatoRepositorio("El valor de " + propiedad + " está vacío.");
        }
        return objeto.substring(inicio, fin);
    }
    private double obtenerNumero(String objeto, String propiedad) throws ExcepcionFormatoRepositorio {
        String valor = obtenerToken(objeto, propiedad);
        try {
            double numero = Double.parseDouble(valor);
            if (!Double.isFinite(numero)) {
                throw new NumberFormatException();
            }
            return numero;
        } catch (NumberFormatException e) {
            throw new ExcepcionFormatoRepositorio("El valor de " + propiedad + " no es un número válido.");
        }
    }
    private boolean obtenerBooleano(String objeto, String propiedad) throws ExcepcionFormatoRepositorio {
        String busqueda = "\"" + propiedad + "\"";
        int posicion = objeto.indexOf(busqueda);
        if (posicion < 0) {
            throw new ExcepcionFormatoRepositorio("No se encontró la propiedad " + propiedad + ".");
        }
        int dosPuntos = objeto.indexOf(':', posicion + busqueda.length());
        if (dosPuntos < 0) {
            throw new ExcepcionFormatoRepositorio("Falta el separador de la propiedad " + propiedad + ".");
        }
        int inicio = dosPuntos + 1;
        while (inicio < objeto.length() && Character.isWhitespace(objeto.charAt(inicio))) {
            inicio++;
        }
        if (objeto.startsWith("true", inicio)) {
            return true;
        }
        if (objeto.startsWith("false", inicio)) {
            return false;
        }
        throw new ExcepcionFormatoRepositorio("El valor de " + propiedad + " debe ser true o false.");
    }
    private String escaparJson(String valor) {
        return valor.replace("\\", "\\\\").replace("\"", "\\\"").replace("\b", "\\b").replace("\f", "\\f").replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
    }
}
