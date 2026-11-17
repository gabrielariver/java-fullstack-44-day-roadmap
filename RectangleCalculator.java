
//día 3: Metodos, Clases y Objetos
import java.util.Scanner;

public class RectangleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("----- Calcular el área de un rectángulo -----");
        System.out.println("Ingrese la base: ");
        double base = scanner.nextDouble();
        System.out.println("Ingrese la altura: ");
        double altura = scanner.nextDouble();

        double area = calcularArea(base, altura);
        double perimetro = calcularPerimetro(base, altura);
        mostrarResultado(area, perimetro);
        scanner.close();
    }

    public static double calcularArea(double base, double altura) {
        return base * altura;
    }

    public static double calcularPerimetro(double base, double altura) {
        return 2 * (base + altura);
    }

    public static void mostrarResultado(double area, double perimetro) {
        System.out.println("El área es: " + area);
        System.out.println("El perímetro es: " + perimetro);
    }
}
