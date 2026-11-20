import java.util.Scanner;

public class StringAnalyzer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Selecciona una categoría:");
        String categoria = scanner.nextLine().trim();

        System.out.println("Categoría: " + categoria);
        System.out.println("Mayúsculas: " + categoria.toUpperCase());
        System.out.println("Número de caracteres: " + categoria.length());
        System.out.println(
                categoria.equalsIgnoreCase("Alimentación"));

        scanner.close();
    }
}
