package codigoFuente.controlador;

import java.util.List;
import javax.swing.JOptionPane;

import codigoFuente.modelo.Reporte;
import codigoFuente.modelo.Ticket;
import codigoFuente.modelo.DetalleVenta;
import codigoFuente.modelo.descuento.Descuento;
import codigoFuente.modelo.descuento.DescuentoArticulo;
import codigoFuente.modelo.descuento.DescuentoCategoria;
import codigoFuente.modelo.descuento.DescuentoVenta;
import codigoFuente.modelo.pago.Pago;
import codigoFuente.modelo.pago.PagoEfectivo;
import codigoFuente.modelo.pago.PagoTarjeta;
import codigoFuente.modelo.pago.PagoTransferencia;
import codigoFuente.excepcion.ExcepcionTicket;
import codigoFuente.vista.VentanaReporteIndividual;

public class ControladorVentanaReporteIndividual {
    private final Reporte reporte;
    private final VentanaReporteIndividual ventana;
    public ControladorVentanaReporteIndividual(Reporte reporte) {
        this.reporte = reporte;
        this.ventana = new VentanaReporteIndividual(reporte);
        configurarEventos();
        cargarTickets();
        ventana.setVisible(true);
    }
    public void configurarEventos() {
        ventana.establecerAccionVerTicket(this::mostrarDetalleTicket);
        ventana.obtenerBotonRegresar().addActionListener(e -> ventana.dispose());
    }
    public void cargarTickets() {
        List<Ticket> tickets = reporte.obtenerTickets();
        Object[][] datos = new Object[tickets.size()][5];
        try {
            for (int i = 0; i < tickets.size(); i++) {
                Ticket ticket = tickets.get(i);
                datos[i][0] = ticket.obtenerIdVenta();
                datos[i][1] = obtenerHora(ticket.obtenerFechaVenta());
                datos[i][2] = String.format("$%.2f", ticket.calcularTotalPagado());
                datos[i][3] = obtenerMetodoPago(ticket.obtenerPago());
                datos[i][4] = "Ver ticket";
            }
            ventana.mostrarTickets(datos);
        } catch (ExcepcionTicket e) {
            JOptionPane.showMessageDialog(ventana, "No fue posible cargar los tickets: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    public String obtenerHora(String fecha) {
        if (fecha == null || fecha.length() < 19) {
            return "Sin hora";
        }
        return fecha.substring(11);
    }
    public String obtenerMetodoPago(Pago pago) {
        if (pago instanceof PagoEfectivo) {
            return "Efectivo";
        }
        if (pago instanceof PagoTarjeta) {
            return "Tarjeta";
        }
        if (pago instanceof PagoTransferencia) {
            return "Transferencia";
        }
        return "Desconocido";
    }
    public void mostrarDetalleTicket(int indice) {
        List<Ticket> tickets = reporte.obtenerTickets();
        if (indice < 0 || indice >= tickets.size()) {
            return;
        }
        Ticket ticket = tickets.get(indice);
        StringBuilder detalle = new StringBuilder();
        try {
            detalle.append("TICKET DE VENTA\n");
            detalle.append("============================================\n");
            detalle.append("Identificador: ").append(ticket.obtenerIdVenta()).append("\n");
            detalle.append("Fecha: ").append(ticket.obtenerFechaVenta()).append("\n\n");
            detalle.append("ARTÍCULOS Y SERVICIOS\n");
            detalle.append("--------------------------------------------\n");
            for (DetalleVenta articulo : ticket.obtenerDetallesVenta()) {
                detalle.append("Nombre: ").append(articulo.obtenerNombreArticulo()).append("\n");
                detalle.append("Cantidad: ").append(articulo.obtenerCantidad()).append("\n");
                detalle.append("Precio unitario: ").append(String.format("$%.2f", articulo.obtenerPrecioUnitario())).append("\n");
                detalle.append("Subtotal: ").append(String.format("$%.2f", articulo.obtenerSubtotal())).append("\n\n");
            }
            detalle.append("DESCUENTOS APLICADOS\n");
            detalle.append("--------------------------------------------\n");
            List<Descuento> descuentos = ticket.obtenerDescuentos();
            if (descuentos.isEmpty()) {
                detalle.append("No se aplicaron descuentos.\n");
            } else {
                for (Descuento descuento : descuentos) {
                    detalle.append("Nombre: ").append(descuento.obtenerNombreDescuento()).append("\n");
                    detalle.append("Identificador: ").append(descuento.obtenerIdDescuento()).append("\n");
                    detalle.append("Porcentaje: ").append(descuento.obtenerPorcentajeDescuento()).append("%\n");
                    detalle.append("Tipo: ").append(obtenerTipoDescuento(descuento)).append("\n\n");
                }
            }
            detalle.append("RESUMEN\n");
            detalle.append("--------------------------------------------\n");
            detalle.append("Subtotal: ").append(String.format("$%.2f", ticket.calcularSubtotalVenta())).append("\n");
            detalle.append("Total pagado: ").append(String.format("$%.2f", ticket.calcularTotalPagado())).append("\n\n");
            detalle.append("INFORMACIÓN DEL PAGO\n");
            detalle.append("--------------------------------------------\n");
            Pago pago = ticket.obtenerPago();
            detalle.append("Método: ").append(obtenerMetodoPago(pago)).append("\n");
            detalle.append("Identificador del pago: ").append(pago.obtenerIdPago()).append("\n");
            detalle.append("Importe: ").append(String.format("$%.2f", pago.obtenerImporte())).append("\n");
            if (pago instanceof PagoEfectivo) {
                PagoEfectivo efectivo = (PagoEfectivo) pago;
                detalle.append("Cantidad recibida: ").append(String.format("$%.2f", efectivo.obtenerCantidadRecibida())).append("\n");
                detalle.append("Cambio: ").append(String.format("$%.2f", efectivo.obtenerCambio())).append("\n");
            } else if (pago instanceof PagoTarjeta) {
                PagoTarjeta tarjeta = (PagoTarjeta) pago;
                detalle.append("Número de tarjeta: ").append(tarjeta.obtenerNumeroDeTarjeta()).append("\n");
            } else if (pago instanceof PagoTransferencia) {
                PagoTransferencia transferencia = (PagoTransferencia) pago;
                detalle.append("Referencia: ").append(transferencia.obtenerNumeroReferencia()).append("\n");
            }
            ventana.mostrarDetalleTicket(detalle.toString());
        } catch (ExcepcionTicket e) {
            JOptionPane.showMessageDialog(ventana, "No fue posible mostrar el detalle del ticket: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    public String obtenerTipoDescuento(Descuento descuento) {
        if (descuento instanceof DescuentoArticulo) {
            return "Artículo";
        }
        if (descuento instanceof DescuentoCategoria) {
            return "Categoría";
        }
        if (descuento instanceof DescuentoVenta) {
            return "Venta";
        }
        return "Desconocido";
    }
}
