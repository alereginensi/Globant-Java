package clase3;
import java.util.Scanner;

public class Num {
    public static void main(String[] args) {
        Scanner miScanner = new Scanner(System.in);
        System.out.print("Ingresa el numero: ");
        int num = miScanner.nextInt();

        if (num == 0) {
            System.out.println("El numero " +num+ " es 0");
        } else if (num < 0) {
            System.out.println("El numero " +num+ " es negativo");
        } else {
            System.out.println("El numero " +num+ " es positivo");
        }
        miScanner.close();
    }
}

