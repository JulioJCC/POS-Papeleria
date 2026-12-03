
package codigoFuente.controlador;

import codigoFuente.modelo.Ticket;
import codigoFuente.modelo.Venta;
import codigoFuente.modelo.pago.Pago;
import codigoFuente.modelo.pago.PagoEfectivo;
import codigoFuente.modelo.pago.PagoTarjeta;
import codigoFuente.modelo.pago.PagoTransferencia;
import codigoFuente.servicio.GestorDatos;
import codigoFuente.servicio.ServicioInventario;
import codigoFuente.servicio.ServicioProcesamientoVenta;
import codigoFuente.servicio.ServicioVenta;
import codigoFuente.vista.VentanaProcesarPago;

import java.util.Map;
import java.util.UUID;

public class ControladorVentanaProcesarPago {
    private final GestorDatos gestorDatos;
    private final Venta venta;
    private final Map<String, String> categoriasPorArticulo;
    private final Runnable accionFinalizarVenta;
    private final ServicioVenta servicioVenta;
    private final ServicioProcesamientoVenta servicioProcesamientoVenta;
    private final VentanaProcesarPago ventana;
    private final double totalVenta;

    public ControladorVentanaProcesarPago(
        GestorDatos gestorDatos,
        Venta venta,
        Map<String, String> categoriasPorArticulo,
        Runnable accionFinalizarVenta
    ) {
        this.gestorDatos = gestorDatos;
        this.venta = venta;
        this.categoriasPorArticulo = categoriasPorArticulo;
        this.accionFinalizarVenta = accionFinalizarVenta;

        this.servicioVenta = new ServicioVenta();

        ServicioInventario servicioInventario = new ServicioInventario(
            gestorDatos.obtenerProductos(),
            gestorDatos.obtenerServicios(),
            gestorDatos.obtenerInsumos()
        );

        this.servicioProcesamientoVenta = new ServicioProcesamientoVenta(
            servicioVenta,
            servicioInventario,
            categoriasPorArticulo
        );

        this.totalVenta = servicioVenta.calcularTotalVenta(
            venta,
            categoriasPorArticulo
        );

        this.ventana = new VentanaProcesarPago(totalVenta);

        configurarEventos();
        ventana.setVisible(true);
    }

    private void configurarEventos() {
        ventana.obtenerBotonConfirmar().addActionListener(
            e -> confirmarPago()
        );

        ventana.obtenerBotonCancelar().addActionListener(
            e -> ventana.dispose()
        );
    }

    private void confirmarPago() {
        try {
            Pago pago = crearPago();

            if (pago == null) {
                return;
            }

            Ticket ticket = servicioProcesamientoVenta.procesarVenta(
                venta,
                pago
            );

            gestorDatos.obtenerTickets().add(ticket);

            try {
                gestorDatos.guardarDatos();
            } catch (Exception e) {
                ventana.mostrarError(
                    "La venta fue procesada, pero no se pudieron guardar " +
                    "los datos.\n" + e.getMessage()
                );
                return;
            }

            String mensajeConfirmacion =
                "La venta se procesó correctamente.\n\n" +
                "Identificador: " + ticket.obtenerIdVenta() + "\n" +
                "Total: $" + String.format("%.2f", totalVenta) + "\n" +
                "Método de pago: " + obtenerMetodoPago(pago);
            if (pago instanceof PagoEfectivo) {
                double cambio = ((PagoEfectivo) pago).obtenerCambio();
                if (cambio > 0) {
                    mensajeConfirmacion +=
                        "\nCambio: $" + String.format("%.2f", cambio);
                }
            }
            ventana.mostrarConfirmacion(mensajeConfirmacion);

            ventana.dispose();

            if (accionFinalizarVenta != null) {
                accionFinalizarVenta.run();
            }

        } catch (IllegalArgumentException | IllegalStateException e) {
            ventana.mostrarError(e.getMessage());
        }
    }

    private Pago crearPago() {
        String idPago = "PAG-" + UUID.randomUUID();

        switch (ventana.obtenerMetodoPago()) {
            case "Efectivo":
                return crearPagoEfectivo(idPago);

            case "Tarjeta":
                return crearPagoTarjeta(idPago);

            case "Transferencia":
                return crearPagoTransferencia(idPago);

            default:
                ventana.mostrarError("Selecciona un método de pago válido.");
                return null;
        }
    }

    private Pago crearPagoEfectivo(String idPago) {
        String textoCantidad = ventana.obtenerCantidadRecibida();

        if (textoCantidad.isEmpty()) {
            ventana.mostrarError("Ingresa la cantidad recibida.");
            return null;
        }

        try {
            double cantidadRecibida = Double.parseDouble(textoCantidad);

            if (!Double.isFinite(cantidadRecibida) ||
                cantidadRecibida < totalVenta) {
                ventana.mostrarError(
                    "La cantidad recibida debe ser igual o mayor al total."
                );
                return null;
            }

            PagoEfectivo pago = new PagoEfectivo(
                idPago,
                totalVenta,
                cantidadRecibida,
                0
            );

            pago.calcularCambio();

            return pago;

        } catch (NumberFormatException e) {
            ventana.mostrarError("Ingresa una cantidad numérica válida.");
            return null;
        }
    }

    private Pago crearPagoTarjeta(String idPago) {
        String numeroTarjeta = ventana.obtenerNumeroTarjeta();

        if (!numeroTarjeta.matches("[0-9]{13,19}")) {
            ventana.mostrarError(
                "Ingresa un número de tarjeta válido de 13 a 19 dígitos."
            );
            return null;
        }

        return new PagoTarjeta(
            idPago,
            totalVenta,
            numeroTarjeta
        );
    }

    private Pago crearPagoTransferencia(String idPago) {
        String referencia = ventana.obtenerReferencia();

        if (referencia.isEmpty()) {
            ventana.mostrarError(
                "Ingresa el número de referencia de la transferencia."
            );
            return null;
        }

        return new PagoTransferencia(
            idPago,
            totalVenta,
            referencia
        );
    }

    private String obtenerMetodoPago(Pago pago) {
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
}
