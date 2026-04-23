package clase6;

import java.util.Scanner;

public class compCadena {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Ingrese la primer palabra");
            String palabra1 = sc.nextLine();

            System.out.println("Ingrese la segunda palabra");
            String palabra2 = sc.nextLine();

            if (palabra1.equals(palabra2)) {
                System.out.println("Sus palabras son iguales");
            } else {
                System.out.println("Sus palabras son distintas");
            }
            sc.close();
        }
    }