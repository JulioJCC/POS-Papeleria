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

import codigoFuente.modelo.Categoria;
import codigoFuente.modelo.articulo.Producto;
import codigoFuente.excepcion.repositorio.ExcepcionLecturaRepositorio;
import codigoFuente.excepcion.repositorio.ExcepcionEscrituraRepositorio;
import codigoFuente.excepcion.repositorio.ExcepcionFormatoRepositorio;

public class RepositorioProducto {
    private final Path rutaArchivo;
    public RepositorioProducto() {
        this("datos/productos.json");
    }
    public RepositorioProducto(String rutaArchivo) {
        this.rutaArchivo = Paths.get(rutaArchivo);
    }
    public void guardarProductos(List<Producto> productos) throws ExcepcionEscrituraRepositorio {
        StringBuilder json = new StringBuilder();
        json.append("[\n");
        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);
            String idCategoria = producto.obtenerCategoriaProducto() != null
                ? producto.obtenerCategoriaProducto().obtenerIdCategoria()
                : "";
            json.append("    {\n");
            json.append("        \"idArticulo\": \"").append(escaparJson(producto.obtenerIdArticulo())).append("\",\n");
            json.append("        \"nombreArticulo\": \"").append(escaparJson(producto.obtenerNombreArticulo())).append("\",\n");
            json.append("        \"descripcionArticulo\": \"").append(escaparJson(producto.obtenerDescripcionArticulo())).append("\",\n");
            json.append("        \"precioArticulo\": ").append(producto.obtenerPrecioArticulo()).append(",\n");
            json.append("        \"estaActivoArticulo\": ").append(producto.obtenerEstaActivoArticulo()).append(",\n");
            json.append("        \"codigoProducto\": \"").append(escaparJson(producto.obtenerCodigoProducto())).append("\",\n");
            json.append("        \"cantidadProducto\": ").append(producto.obtenerCantidadProducto()).append(",\n");
            json.append("        \"idCategoria\": \"").append(escaparJson(idCategoria)).append("\"\n");
            json.append("    }");
            if (i < productos.size() - 1) {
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
            throw new ExcepcionEscrituraRepositorio("No fue posible guardar los productos.", e);
        }
    }
    public List<Producto> cargarProductos(List<Categoria> categorias) throws ExcepcionLecturaRepositorio, ExcepcionEscrituraRepositorio, ExcepcionFormatoRepositorio {
        List<Producto> productos = new ArrayList<>();
        if (Files.notExists(rutaArchivo)) {
            guardarProductos(productos);
            return productos;
        }
        String json;
        try {
            json = Files.readString(rutaArchivo, StandardCharsets.UTF_8).trim();
        } catch (IOException e) {
            throw new ExcepcionLecturaRepositorio("No fue posible leer el archivo de productos.", e);
        }
        if (json.isEmpty() || json.equals("[]")) {
            return productos;
        }
        if (!json.startsWith("[") || !json.endsWith("]")) {
            throw new ExcepcionFormatoRepositorio("El archivo de productos no contiene un arreglo JSON válido.");
        }
        Map<String, Categoria> categoriasPorId = new HashMap<>();
        for (Categoria categoria : categorias) {
            categoriasPorId.put(categoria.obtenerIdCategoria(), categoria);
        }
        List<String> objetos = extraerObjetos(json);
        for (String objeto : objetos) {
            String id = obtenerValor(objeto, "idArticulo");
            String nombre = obtenerValor(objeto, "nombreArticulo");
            String descripcion = obtenerValor(objeto, "descripcionArticulo");
            double precio = obtenerNumero(objeto, "precioArticulo");
            boolean activo = obtenerBooleano(objeto, "estaActivoArticulo");
            String codigo = obtenerValor(objeto, "codigoProducto");
            int cantidad = obtenerEntero(objeto, "cantidadProducto");
            String idCategoria = obtenerValor(objeto, "idCategoria");
            if (id == null || nombre == null || descripcion == null || codigo == null || idCategoria == null) {
                throw new ExcepcionFormatoRepositorio("Hay un producto con información incompleta en el archivo JSON.");
            }
            Categoria categoria = categoriasPorId.get(idCategoria);
            if (categoria == null) {
                throw new ExcepcionFormatoRepositorio("No se encontró la categoría " + idCategoria + " del producto " + id + ".");
            }
            productos.add(new Producto(id, nombre, descripcion, precio, activo, codigo, cantidad, categoria));
        }
        return productos;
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
    private int obtenerEntero(String objeto, String propiedad) throws ExcepcionFormatoRepositorio {
        String valor = obtenerToken(objeto, propiedad);
        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            throw new ExcepcionFormatoRepositorio("El valor de " + propiedad + " no es un número entero válido.");
        }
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
