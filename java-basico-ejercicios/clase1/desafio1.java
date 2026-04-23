package clase1;
import java.util.Scanner;

public class desafio1 {
    public static void main(String[] args) {
        Scanner miScanner = new Scanner(System.in);
        System.out.print("Ingresa el numero: ");
        int num = miScanner.nextInt();

        if (num % 2 == 0) {
            System.out.println("El numero " +num+ " es par");
        }
        else {
            System.out.println("El numero " +num+ " es impar");
        }
        miScanner.close();
    }
}