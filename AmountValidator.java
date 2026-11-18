import java.util.Scanner;

public class AmountValidator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double monto;
        
        do {
            System.out.print("Ingrese sus ingresos: ");

            // 1. Validar el tipo de dato mediante while.
            while (!scanner.hasNextDouble()) {
                System.out.println("Debes ingresar un número");
                scanner.next();
                System.out.println("Intentalo nuevamente: ");
            }

            monto = scanner.nextDouble();

            // 3. Mostrar un mensaje si el monto es inválido.
            if (monto <= 0){
                System.out.println("Monto inválido");
            }

        } while ( monto <= 0 );

        scanner.close();
    
    }
}