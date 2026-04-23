package clase6;

import java.util.Scanner;

public class mayusYmin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la palabra");
        String palabra = sc.nextLine();
        System.out.println("Ingrese 1 para que la palabra este en mayusculas o 2 para minusculas");
        int op = sc.nextInt();
        if (op == 1) {
            System.out.println(palabra.toUpperCase());
        } else if (op == 2) {
            System.out.println(palabra.toLowerCase());
        }
        sc.close();
    }
}