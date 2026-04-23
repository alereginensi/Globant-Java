package clase5;
import java.util.Scanner;
import java.util.InputMismatchException;
public class restoExcepcion {
    public static void main(String[] args) {
        Scanner miScanner = new Scanner(System.in);
        System.out.print("Ingresa dos numeros enteros: ");
        int num1 = miScanner.nextInt();
        int num2 = miScanner.nextInt();
        try {
            int resultado = num1 - num2;
            System.out.println("El resultado es: " + resultado);
            } catch (InputMismatchException e) {
            System.out.println("Debe ingresar numeros");
            }
            miScanner.close();
}
}
