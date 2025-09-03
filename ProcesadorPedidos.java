import java.util.List;

// ====== PROCESADOR PRINCIPAL ======
public class ProcesadorPedidos {

    private final CalculadoraPrecios calculadoraPrecios;
    private final ServicioPago servicioPago;
    private final ServicioEmail servicioEmail;
    private final ServicioInventario servicioInventario;

    public ProcesadorPedidos(CalculadoraPrecios calculadoraPrecios,
                             ServicioPago servicioPago,
                             ServicioEmail servicioEmail,
                             ServicioInventario servicioInventario) {
        this.calculadoraPrecios = calculadoraPrecios;
        this.servicioPago = servicioPago;
        this.servicioEmail = servicioEmail;
        this.servicioInventario = servicioInventario;
    }

    public void procesarPedido(int idCliente, String nombreCliente, String direccionCliente,
                               List<Integer> idsProductos, List<Integer> cantidades,
                               boolean aplicaDescuento, double porcentajeDescuento,
                               boolean envioExpress, String metodoPago) {

        double subtotal = calculadoraPrecios.calcularSubtotal(idsProductos, cantidades);
        double total = calculadoraPrecios.calcularTotal(subtotal, aplicaDescuento, porcentajeDescuento, envioExpress);

        // Procesar pago
        servicioPago.procesarPago(metodoPago, total);

        // Enviar confirmación por email
        servicioEmail.enviarConfirmacion(nombreCliente, direccionCliente, total);

        // Actualizar inventario
        servicioInventario.actualizarStock(idsProductos, cantidades);
    }
}
