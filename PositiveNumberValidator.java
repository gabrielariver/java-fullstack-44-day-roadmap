//Día 3: Bucles, Do While
import java.util.Scanner;

public class PositiveNumberValidator {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int number;

        do {
            System.out.println("Ingresa un número positivo: ");
            number = scanner.nextInt();
            if (number <= 0) {
                System.out.println("Número inválido. Intenta de nuevo.");
            } else {
                System.out.println("Número válido: " + number);
            }
        } while (number <= 0);

        scanner.close();

    }
    
}
