package clase5;
import java.util.Scanner;
public class divisionSegura {
    public static void main(String[] args) {
        Scanner miScanner = new Scanner(System.in);
        System.out.print("Ingresa dos numeros enteros: ");
        double num1 = miScanner.nextInt();
        double num2 = miScanner.nextInt();
        try {
            double resultado = num1 / num2;
            System.out.println("El resultado es: " + resultado);
            } catch (ArithmeticException e) {
            System.out.println("Error: División por cero.");
            }
            miScanner.close();
}
}   
