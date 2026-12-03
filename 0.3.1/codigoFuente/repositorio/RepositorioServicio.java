package codigoFuente.repositorio;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import codigoFuente.modelo.articulo.Servicio;
import codigoFuente.excepcion.repositorio.ExcepcionLecturaRepositorio;
import codigoFuente.excepcion.repositorio.ExcepcionEscrituraRepositorio;
import codigoFuente.excepcion.repositorio.ExcepcionFormatoRepositorio;

public class RepositorioServicio {
    private final Path rutaArchivo;
    public RepositorioServicio() {
        this("datos/servicios.json");
    }
    public RepositorioServicio(String rutaArchivo) {
        this.rutaArchivo = Paths.get(rutaArchivo);
    }
    public void guardarServicios(List<Servicio> servicios) throws ExcepcionEscrituraRepositorio {
        StringBuilder json = new StringBuilder();
        json.append("[\n");
        for (int i = 0; i < servicios.size(); i++) {
            Servicio servicio = servicios.get(i);
            json.append("    {\n");
            json.append("        \"idArticulo\": \"").append(escaparJson(servicio.obtenerIdArticulo())).append("\",\n");
            json.append("        \"nombreArticulo\": \"").append(escaparJson(servicio.obtenerNombreArticulo())).append("\",\n");
            json.append("        \"descripcionArticulo\": \"").append(escaparJson(servicio.obtenerDescripcionArticulo())).append("\",\n");
            json.append("        \"precioArticulo\": ").append(servicio.obtenerPrecioArticulo()).append(",\n");
            json.append("        \"estaActivoArticulo\": ").append(servicio.obtenerEstaActivoArticulo()).append(",\n");
            json.append("        \"consumoDeInsumo\": {\n");
            Map<String, Double> consumo = servicio.obtenerConsumoDeInsumo();
            int j = 0;
            for (Map.Entry<String, Double> insumo : consumo.entrySet()) {
                json.append("            \"").append(escaparJson(insumo.getKey())).append("\": ");
                json.append(insumo.getValue());
                if (j < consumo.size() - 1) {
                    json.append(",");
                }
                json.append("\n");
                j++;
            }
            json.append("        }\n");
            json.append("    }");
            if (i < servicios.size() - 1) {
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
            throw new ExcepcionEscrituraRepositorio("No fue posible guardar los servicios.", e);
        }
    }
    public List<Servicio> cargarServicios() throws ExcepcionLecturaRepositorio, ExcepcionEscrituraRepositorio, ExcepcionFormatoRepositorio {
        List<Servicio> servicios = new ArrayList<>();
        if (Files.notExists(rutaArchivo)) {
            guardarServicios(servicios);
            return servicios;
        }
        String json;
        try {
            json = Files.readString(rutaArchivo, StandardCharsets.UTF_8).trim();
        } catch (IOException e) {
            throw new ExcepcionLecturaRepositorio("No fue posible leer el archivo de servicios.", e);
        }
        if (json.isEmpty() || json.equals("[]")) {
            return servicios;
        }
        if (!json.startsWith("[") || !json.endsWith("]")) {
            throw new ExcepcionFormatoRepositorio("El archivo de servicios no contiene un arreglo JSON válido.");
        }
        List<String> objetos = extraerObjetos(json);
        for (String objeto : objetos) {
            String id = obtenerValor(objeto, "idArticulo");
            String nombre = obtenerValor(objeto, "nombreArticulo");
            String descripcion = obtenerValor(objeto, "descripcionArticulo");
            double precio = obtenerNumero(objeto, "precioArticulo");
            boolean activo = obtenerBooleano(objeto, "estaActivoArticulo");
            Map<String, Double> consumo = obtenerConsumo(objeto);
            if (id == null || nombre == null || descripcion == null) {
                throw new ExcepcionFormatoRepositorio("Hay un servicio con información incompleta en el archivo JSON.");
            }
            servicios.add(new Servicio(id, nombre, descripcion, precio, activo, consumo));
        }
        return servicios;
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
                    throw new ExcepcionFormatoRepositorio("El JSON contiene llaves incorrectas.");
                }
                if (profundidad == 0 && inicio >= 0) {
                    objetos.add(json.substring(inicio, i + 1));
                    inicio = -1;
                }
            }
        }
        if (dentroDeCadena || profundidad != 0) {
            throw new ExcepcionFormatoRepositorio("El JSON está incompleto o contiene errores.");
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
    private Map<String, Double> obtenerConsumo(String objeto) throws ExcepcionFormatoRepositorio {
        String propiedad = "\"consumoDeInsumo\"";
        int posicion = objeto.indexOf(propiedad);
        if (posicion < 0) {
            throw new ExcepcionFormatoRepositorio("No se encontró la propiedad consumoDeInsumo.");
        }
        int inicio = objeto.indexOf('{', posicion + propiedad.length());
        if (inicio < 0) {
            throw new ExcepcionFormatoRepositorio("El consumo de insumos no tiene un objeto JSON válido.");
        }
        int profundidad = 1;
        boolean dentroDeCadena = false;
        boolean escape = false;
        int fin = -1;
        for (int i = inicio + 1; i < objeto.length(); i++) {
            char caracter = objeto.charAt(i);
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
                profundidad++;
            } else if (caracter == '}') {
                profundidad--;
                if (profundidad == 0) {
                    fin = i;
                    break;
                }
            }
        }
        if (fin < 0) {
            throw new ExcepcionFormatoRepositorio("El objeto consumoDeInsumo no está cerrado.");
        }
        String contenido = objeto.substring(inicio + 1, fin).trim();
        Map<String, Double> consumo = new HashMap<>();
        if (contenido.isEmpty()) {
            return consumo;
        }
        int indice = 0;
        while (indice < contenido.length()) {
            while (indice < contenido.length() && (Character.isWhitespace(contenido.charAt(indice)) || contenido.charAt(indice) == ',')) {
                indice++;
            }
            if (indice >= contenido.length() || contenido.charAt(indice) != '"') {
                throw new ExcepcionFormatoRepositorio("Se esperaba un identificador de insumo en consumoDeInsumo.");
            }
            indice++;
            StringBuilder clave = new StringBuilder();
            boolean claveEscape = false;
            boolean cerrada = false;
            while (indice < contenido.length()) {
                char caracter = contenido.charAt(indice++);
                if (claveEscape) {
                    switch (caracter) {
                        case '"': clave.append('"'); break;
                        case '\\': clave.append('\\'); break;
                        case '/': clave.append('/'); break;
                        case 'b': clave.append('\b'); break;
                        case 'f': clave.append('\f'); break;
                        case 'n': clave.append('\n'); break;
                        case 'r': clave.append('\r'); break;
                        case 't': clave.append('\t'); break;
                        default: throw new ExcepcionFormatoRepositorio("Secuencia de escape no válida en la clave del insumo.");
                    }
                    claveEscape = false;
                } else if (caracter == '\\') {
                    claveEscape = true;
                } else if (caracter == '"') {
                    cerrada = true;
                    break;
                } else {
                    clave.append(caracter);
                }
            }
            if (!cerrada) {
                throw new ExcepcionFormatoRepositorio("La clave del insumo no está cerrada correctamente.");
            }
            while (indice < contenido.length() && Character.isWhitespace(contenido.charAt(indice))) {
                indice++;
            }
            if (indice >= contenido.length() || contenido.charAt(indice++) != ':') {
                throw new ExcepcionFormatoRepositorio("Falta el separador de la clave del insumo.");
            }
            while (indice < contenido.length() && Character.isWhitespace(contenido.charAt(indice))) {
                indice++;
            }
            int inicioNumero = indice;
            while (indice < contenido.length()) {
                char caracter = contenido.charAt(indice);
                if (Character.isDigit(caracter) || caracter == '-' || caracter == '+' || caracter == '.' || caracter == 'e' || caracter == 'E') {
                    indice++;
                } else {
                    break;
                }
            }
            if (inicioNumero == indice) {
                throw new ExcepcionFormatoRepositorio("Falta la cantidad del insumo " + clave + ".");
            }
            try {
                double cantidad = Double.parseDouble(contenido.substring(inicioNumero, indice));
                if (!Double.isFinite(cantidad) || cantidad <= 0) {
                    throw new NumberFormatException();
                }
                consumo.put(clave.toString(), cantidad);
            } catch (NumberFormatException e) {
                throw new ExcepcionFormatoRepositorio("La cantidad del insumo " + clave + " no es válida.");
            }
            while (indice < contenido.length() && Character.isWhitespace(contenido.charAt(indice))) {
                indice++;
            }
            if (indice < contenido.length() && contenido.charAt(indice) != ',') {
                throw new ExcepcionFormatoRepositorio("Separador no válido en consumoDeInsumo.");
            }
        }
        return consumo;
    }
    private String escaparJson(String valor) {
        return valor.replace("\\", "\\\\").replace("\"", "\\\"").replace("\b", "\\b").replace("\f", "\\f").replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
    }
}
