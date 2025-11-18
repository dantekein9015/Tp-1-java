import java.util.Scanner;

public class EjemploCorregido {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine();  // Corrección

        System.out.println("Hola, " + nombre);
    }
}

