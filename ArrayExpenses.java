public class ArrayExpenses {
    public static void main(String[] args) {
        int[] gastos = { 1, 2, 3, 4, 5 };

        // se declara la variable fuera del bucle porque es una variable local, además
        // sintacticamente no sería correcto excribirle dentro del bucle porque se necesita consevar la suma entre iteraciones.
        int total = 0;

        for (int gasto : gastos) {
            total += gasto;

        }

        System.out.println(total);

        for (int i = 0; i < gastos.length; i++) {
            System.out.println("Gasto " + (i + 1) + ": " + gastos[i]);
        }

    }
}
