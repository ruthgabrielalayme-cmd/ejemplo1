import java.util.List;

public class ServicioInventario {
    public void actualizarStock(List<Integer> idsProductos, List<Integer> cantidades) {
        for (int i = 0; i < idsProductos.size(); i++) {
            System.out.println("Actualizando inventario: Producto " + idsProductos.get(i) +
                               ", reducido en " + cantidades.get(i) + " unidades");
        }
    }
}
