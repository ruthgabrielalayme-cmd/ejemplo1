public class ServicioEmail {
    public void enviarConfirmacion(String nombreCliente, String direccionCliente, double total) {
        System.out.println("Enviando email a: " + nombreCliente);
        System.out.println("Dirección de envío: " + direccionCliente);
        System.out.println("Total de la compra: $" + total);
    }
}
