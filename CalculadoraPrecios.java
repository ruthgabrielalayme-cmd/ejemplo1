import java.util.List;

public class CalculadoraPrecios {

    public double calcularSubtotal(List<Integer> idsProductos, List<Integer> cantidades) {
        double subtotal = 0;
        for (int i = 0; i < idsProductos.size(); i++) {
            double precio = obtenerPrecioProducto(idsProductos.get(i));
            subtotal += precio * cantidades.get(i);
        }
        return subtotal;
    }

    public double calcularTotal(double subtotal, boolean aplicaDescuento, double porcentajeDescuento, boolean envioExpress) {
        double total = aplicarDescuento(subtotal, aplicaDescuento, porcentajeDescuento);
        if (envioExpress) {
            total += 10.0; // Costo fijo de envío express
        }
        return total;
    }

    private double aplicarDescuento(double subtotal, boolean aplicaDescuento, double porcentajeDescuento) {
        if (aplicaDescuento) {
            return subtotal - (subtotal * porcentajeDescuento);
        }
        return subtotal;
    }

    private double obtenerPrecioProducto(int idProducto) {
        // Simulación de base de datos
        return idProducto * 10.0;
    }
}
