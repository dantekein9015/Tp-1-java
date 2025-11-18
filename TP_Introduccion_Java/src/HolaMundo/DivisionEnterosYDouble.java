import java.util.Scanner;

public class DivisionEnterosYDouble {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        int a = teclado.nextInt();

        System.out.print("Ingrese el segundo número: ");
        int b = teclado.nextInt();

        // División entera
        int divisionEntera = a / b;
        System.out.println("División entera (int): " + divisionEntera);

        // División decimal usando double
        double divisionDecimal = (double) a / b;
        System.out.println("División decimal (double): " + divisionDecimal);
    }
}
