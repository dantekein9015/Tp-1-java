import java.util.Scanner;

public class ScannerNombreEdad {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese su nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Ingrese su edad: ");
        int edad = teclado.nextInt();

        System.out.println("Hola " + nombre + ", tenés " + edad + " años.");
    }
}

