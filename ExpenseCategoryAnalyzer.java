public class ExpenseCategoryAnalyzer {
    public static void main(String[] args) {
        String[] categorias = {
                "Alimentación",
                "Transporte",
                "Entretenimiento",
                "Salud",
                "Educación"
        };

        double[] gastos = {
                180.50,
                45.00,
                75.25,
                120.00,
                60.00
        };

        double totalGastos = 0;

        for (double gasto : gastos) {
            totalGastos += gasto;
        }

        System.out.println("\n=== Expense Category Analyzer ===\n");
        for (int i = 0; i < categorias.length; i++) {
            System.out.println(categorias[i] + ": " + gastos[i]);
        }

        System.out.println("\nTotal de gastos: " + totalGastos);

        double promedio = totalGastos / gastos.length;
        System.out.println("Promedio: " + promedio);

        // Keep the index of the highest expense to identify its category.
        int valorMaximo = 0;
        for (int i = 0; i < gastos.length; i++) {
            if (gastos[i] > gastos[valorMaximo]) {
                valorMaximo = i;
            }
        }

        System.out.println("Categoría con mayor gasto: " + categorias[valorMaximo]);

        // Count categories whose expenses exceed the $100 threshold.
        int gastosSuperiores = 0;
        for (int i = 0; i < gastos.length; i++) {
            if (gastos[i] > 100) {
                gastosSuperiores++;
            }
        }

        System.out.println("Categoría con gastos superiores a $100: " + gastosSuperiores);
    }
}
