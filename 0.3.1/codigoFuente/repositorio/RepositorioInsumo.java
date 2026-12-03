
package codigoFuente.repositorio;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import codigoFuente.modelo.Insumo;
import codigoFuente.excepcion.repositorio.ExcepcionLecturaRepositorio;
import codigoFuente.excepcion.repositorio.ExcepcionEscrituraRepositorio;
import codigoFuente.excepcion.repositorio.ExcepcionFormatoRepositorio;

public class RepositorioInsumo {
    private final Path rutaArchivo;
    public RepositorioInsumo() {
        this("datos/insumos.json");
    }
    public RepositorioInsumo(String rutaArchivo) {
        this.rutaArchivo = Paths.get(rutaArchivo);
    }
    public void guardarInsumos(List<Insumo> insumos) throws ExcepcionEscrituraRepositorio {
        StringBuilder json = new StringBuilder();
        json.append("[\n");
        for (int i = 0; i < insumos.size(); i++) {
            Insumo insumo = insumos.get(i);
            json.append("    {\n");
            json.append("        \"idInsumo\": \"").append(escaparJson(insumo.obtenerIdInsumo())).append("\",\n");
            json.append("        \"nombreInsumo\": \"").append(escaparJson(insumo.obtenerNombreInsumo())).append("\",\n");
            json.append("        \"descripcionInsumo\": \"").append(escaparJson(insumo.obtenerDescripcionInsumo())).append("\",\n");
            json.append("        \"cantidadInsumo\": ").append(insumo.obtenerCantidadInsumo()).append(",\n");
            json.append("        \"unidadDeMedidaInsumo\": \"").append(escaparJson(insumo.obtenerUnidadDeMedidaInsumo())).append("\",\n");
            json.append("        \"costoPorUnidadInsumo\": ").append(insumo.obtenerCostoPorUnidadInsumo()).append("\n");
            json.append("    }");
            if (i < insumos.size() - 1) {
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
            throw new ExcepcionEscrituraRepositorio("No fue posible guardar los insumos.", e);
        }
    }
    public List<Insumo> cargarInsumos() throws ExcepcionLecturaRepositorio, ExcepcionEscrituraRepositorio, ExcepcionFormatoRepositorio {
        List<Insumo> insumos = new ArrayList<>();
        if (Files.notExists(rutaArchivo)) {
            guardarInsumos(insumos);
            return insumos;
        }
        String json;
        try {
            json = Files.readString(rutaArchivo, StandardCharsets.UTF_8).trim();
        } catch (IOException e) {
            throw new ExcepcionLecturaRepositorio("No fue posible leer el archivo de insumos.", e);
        }
        if (json.isEmpty() || json.equals("[]")) {
            return insumos;
        }
        if (!json.startsWith("[") || !json.endsWith("]")) {
            throw new ExcepcionFormatoRepositorio("El archivo de insumos no contiene un arreglo JSON válido.");
        }
        List<String> objetos = extraerObjetos(json);
        for (String objeto : objetos) {
            String id = obtenerValor(objeto, "idInsumo");
            String nombre = obtenerValor(objeto, "nombreInsumo");
            String descripcion = obtenerValor(objeto, "descripcionInsumo");
            String unidad = obtenerValor(objeto, "unidadDeMedidaInsumo");
            double cantidad = obtenerNumero(objeto, "cantidadInsumo");
            double costo = obtenerNumero(objeto, "costoPorUnidadInsumo");
            if (id == null || nombre == null || unidad == null) {
                throw new ExcepcionFormatoRepositorio("Hay un insumo con información incompleta en el archivo JSON.");
            }
            insumos.add(new Insumo(
                id,
                nombre,
                descripcion == null ? "Sin descripción" : descripcion,
                cantidad,
                unidad,
                costo
            ));
        }
        return insumos;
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
    private double obtenerNumero(String objeto, String propiedad) throws ExcepcionFormatoRepositorio {
        String busqueda = "\"" + propiedad + "\"";
        int posicion = objeto.indexOf(busqueda);
        if (posicion < 0) {
            throw new ExcepcionFormatoRepositorio("No se encontró la propiedad numérica " + propiedad + ".");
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
        try {
            if (inicio == fin) {
                throw new NumberFormatException();
            }
            double numero = Double.parseDouble(objeto.substring(inicio, fin));
            if (!Double.isFinite(numero)) {
                throw new NumberFormatException();
            }
            return numero;
        } catch (NumberFormatException e) {
            throw new ExcepcionFormatoRepositorio("El valor de " + propiedad + " no es un número válido.");
        }
    }
    private String escaparJson(String valor) {
        return valor.replace("\\", "\\\\").replace("\"", "\\\"").replace("\b", "\\b").replace("\f", "\\f").replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
    }
}
