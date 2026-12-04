import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TransactionManager {
    public static void main(String[] args) {
       
        List<Transaction> transacciones = new ArrayList<>();
        transacciones.add(new Transaction("Comida", 50.0));
        transacciones.add(new Transaction("Transporte", 20.0));
        transacciones.add(new Transaction("Entretenimiento", 30.0));
        transacciones.add(new Transaction("Salud", 100.0));
        System.out.println("Cantidad de transacciones: " + transacciones.size());

        Set<String> categoriasUnicas = new HashSet<>();
        for (Transaction transaccion : transacciones) {
            categoriasUnicas.add(transaccion.getCategoria());
        }

        System.out.println("Categorías únicas: " + categoriasUnicas);

        Map<String, Double> totalesPorCategoria = new HashMap<>();
        for (Transaction transaccion : transacciones) {
            String categoria = transaccion.getCategoria();
            double monto = transaccion.getMonto();
            double totalPrevio = totalesPorCategoria.getOrDefault(categoria, 0.0);
            totalesPorCategoria.put(categoria, totalPrevio + monto);
        }

        System.out.println("Totales por categoría:");
        for (Map.Entry<String, Double> entry : totalesPorCategoria.entrySet()) {
            System.out.println("Categoría: " + entry.getKey() + ", Total: $" + entry.getValue());
        }
    }
}
