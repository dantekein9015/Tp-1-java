import java.util.Scanner;

public class OperacionesAritmeticas {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese un número entero: ");
        int a = teclado.nextInt();

        System.out.print("Ingrese otro número entero: ");
        int b = teclado.nextInt();

        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicación: " + (a * b));

        // División entera
        System.out.println("División: " + (a / b));
    }
}
