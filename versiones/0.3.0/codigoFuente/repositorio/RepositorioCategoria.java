package codigoFuente.repositorio;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import codigoFuente.modelo.Categoria;
import codigoFuente.excepcion.repositorio.ExcepcionLecturaRepositorio;
import codigoFuente.excepcion.repositorio.ExcepcionEscrituraRepositorio;
import codigoFuente.excepcion.repositorio.ExcepcionFormatoRepositorio;

public class RepositorioCategoria {
    private final Path rutaArchivo;
    public RepositorioCategoria() {
        this("datos/categorias.json");
    }
    public RepositorioCategoria(String rutaArchivo) {
        this.rutaArchivo = Paths.get(rutaArchivo);
    }
    public void guardarCategorias(List<Categoria> categorias) throws ExcepcionEscrituraRepositorio {
        StringBuilder json = new StringBuilder();
        json.append("[\n");
        for (int i = 0; i < categorias.size(); i++) {
            Categoria categoria = categorias.get(i);
            json.append("    {\n");
            json.append("        \"idCategoria\": \"").append(escaparJson(categoria.obtenerIdCategoria())).append("\",\n");
            json.append("        \"nombreCategoria\": \"").append(escaparJson(categoria.obtenerNombreCategoria())).append("\",\n");
            json.append("        \"descripcionCategoria\": \"").append(escaparJson(categoria.obtenerDescripcionCategoria())).append("\"\n");
            json.append("    }");
            if (i < categorias.size() - 1) {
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
            throw new ExcepcionEscrituraRepositorio("No fue posible guardar las categorías en el archivo " + rutaArchivo + ".", e);
        }
    }
    public List<Categoria> cargarCategorias() throws ExcepcionLecturaRepositorio, ExcepcionEscrituraRepositorio, ExcepcionFormatoRepositorio {
        List<Categoria> categorias = new ArrayList<>();
        if (Files.notExists(rutaArchivo)) {
            categorias.add(new Categoria("CAT000", "Sin categoría", "Categoría predeterminada para artículos sin categoría asignada"));
            guardarCategorias(categorias);
            return categorias;
        }
        String json;
        try {
            json = Files.readString(rutaArchivo, StandardCharsets.UTF_8).trim();
        } catch (IOException e) {
            throw new ExcepcionLecturaRepositorio("No fue posible leer las categorías del archivo " + rutaArchivo + ".", e);
        }
        if (json.isEmpty() || json.equals("[]")) {
            return categorias;
        }
        if (!json.startsWith("[") || !json.endsWith("]")) {
            throw new ExcepcionFormatoRepositorio("El archivo de categorías no contiene un arreglo JSON válido.");
        }
        List<String> objetos = extraerObjetos(json);
        for (String objeto : objetos) {
            String id = obtenerValor(objeto, "idCategoria");
            String nombre = obtenerValor(objeto, "nombreCategoria");
            String descripcion = obtenerValor(objeto, "descripcionCategoria");
            if (id == null || nombre == null || descripcion == null) {
                throw new ExcepcionFormatoRepositorio("Hay una categoría con información incompleta en el archivo " + rutaArchivo + ".");
            }
            categorias.add(new Categoria(id, nombre, descripcion));
        }
        return categorias;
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
                    throw new ExcepcionFormatoRepositorio(
                        "El JSON de categorías contiene llaves incorrectas."
                    );
                }
                if (profundidad == 0 && inicio >= 0) {
                    objetos.add(json.substring(inicio, i + 1));
                    inicio = -1;
                }
            }
        }
        if (dentroDeCadena || profundidad != 0) {
            throw new ExcepcionFormatoRepositorio("El JSON de categorías está incompleto o contiene errores.");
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
            throw new ExcepcionFormatoRepositorio("Falta el separador de la propiedad " + propiedad + " en las categorías.");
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
                    default: throw new ExcepcionFormatoRepositorio("Secuencia de escape no válida en la propiedad " + propiedad + ".");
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
        throw new ExcepcionFormatoRepositorio("La cadena de la propiedad " + propiedad + " no está cerrada correctamente.");
    }
    private String escaparJson(String valor) {
        return valor.replace("\\", "\\\\").replace("\"", "\\\"").replace("\b", "\\b").replace("\f", "\\f").replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
    }
}
