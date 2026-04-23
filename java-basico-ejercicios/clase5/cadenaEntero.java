package clase5;
import java.util.Scanner;
public class cadenaEntero {
    public static void main(String[] args) {
        Scanner miScanner = new Scanner(System.in);
        System.out.print("Ingresa una cadena de caracteres que represente un número entero ");
        String palabra = miScanner.nextLine();
        try {
            int numero = Integer.parseInt(palabra);
            System.out.println("El numero es: " + numero);
            } catch (NumberFormatException e) {
            System.out.println("La cadena no se puede convertir en un numero");
            }
            miScanner.close();
}
}
