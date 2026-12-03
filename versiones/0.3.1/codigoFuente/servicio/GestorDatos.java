package codigoFuente.servicio;

import java.util.ArrayList;
import java.util.List;

import codigoFuente.excepcion.repositorio.ExcepcionLecturaRepositorio;
import codigoFuente.excepcion.repositorio.ExcepcionEscrituraRepositorio;
import codigoFuente.excepcion.repositorio.ExcepcionFormatoRepositorio;
import codigoFuente.modelo.Categoria;
import codigoFuente.modelo.Insumo;
import codigoFuente.modelo.articulo.Producto;
import codigoFuente.modelo.articulo.Servicio;
import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.modelo.Ticket;
import codigoFuente.repositorio.RepositorioCategoria;
import codigoFuente.repositorio.RepositorioInsumo;
import codigoFuente.repositorio.RepositorioProducto;
import codigoFuente.repositorio.RepositorioServicio;
import codigoFuente.repositorio.RepositorioDescuento;
import codigoFuente.repositorio.RepositorioTicket;

public class GestorDatos {
    private final RepositorioCategoria repositorioCategoria;
    private final RepositorioInsumo repositorioInsumo;
    private final RepositorioProducto repositorioProducto;
    private final RepositorioServicio repositorioServicio;
    private final RepositorioDescuento repositorioDescuento;
    private final RepositorioTicket repositorioTicket;
    private List<Categoria> categorias;
    private List<Insumo> insumos;
    private List<Producto> productos;
    private List<Servicio> servicios;
    private List<Descuento> descuentos;
    private List<Ticket> tickets;
    public GestorDatos() {
        repositorioCategoria = new RepositorioCategoria();
        repositorioInsumo = new RepositorioInsumo();
        repositorioProducto = new RepositorioProducto();
        repositorioServicio = new RepositorioServicio();
        repositorioDescuento = new RepositorioDescuento();
        repositorioTicket = new RepositorioTicket();
        categorias = new ArrayList<>();
        insumos = new ArrayList<>();
        productos = new ArrayList<>();
        servicios = new ArrayList<>();
        descuentos = new ArrayList<>();
        tickets = new ArrayList<>();
    }
    public void cargarDatos() throws ExcepcionLecturaRepositorio, ExcepcionEscrituraRepositorio, ExcepcionFormatoRepositorio {
        categorias = repositorioCategoria.cargarCategorias();
        insumos = repositorioInsumo.cargarInsumos();
        productos = repositorioProducto.cargarProductos(categorias);
        servicios = repositorioServicio.cargarServicios();
        descuentos = repositorioDescuento.cargarDescuentos();
        tickets = repositorioTicket.cargarTickets();
    }
    public void guardarDatos() throws ExcepcionEscrituraRepositorio, ExcepcionFormatoRepositorio {
        repositorioCategoria.guardarCategorias(categorias);
        repositorioInsumo.guardarInsumos(insumos);
        repositorioProducto.guardarProductos(productos);
        repositorioServicio.guardarServicios(servicios);
        repositorioDescuento.guardarDescuentos(descuentos);
        repositorioTicket.guardarTickets(tickets);
    }
    public void guardarCategorias() throws ExcepcionEscrituraRepositorio {
        repositorioCategoria.guardarCategorias(categorias);
    }
    public void guardarInsumos() throws ExcepcionEscrituraRepositorio {
        repositorioInsumo.guardarInsumos(insumos);
    }
    public void guardarProductos() throws ExcepcionEscrituraRepositorio {
        repositorioProducto.guardarProductos(productos);
    }
    public void guardarServicios() throws ExcepcionEscrituraRepositorio {
        repositorioServicio.guardarServicios(servicios);
    }
    public void guardarDescuentos()
        throws ExcepcionEscrituraRepositorio, ExcepcionFormatoRepositorio {
        repositorioDescuento.guardarDescuentos(descuentos);
    }
    public List<Categoria> obtenerCategorias() {
        return categorias;
    }
    public List<Insumo> obtenerInsumos() {
        return insumos;
    }
    public List<Producto> obtenerProductos() {
        return productos;
    }
    public List<Servicio> obtenerServicios() {
        return servicios;
    }
    public List<Descuento> obtenerDescuentos() {
        return descuentos;
    }
    public List<Ticket> obtenerTickets() {
        return tickets;
    }
}
