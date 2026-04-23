package clase4;

import java.util.Scanner;

public class calificaciones {
        public static void main(String[] args) {
        Scanner miScanner = new Scanner(System.in);
        System.out.print("Ingresa un numero del 1 al 5: ");
        int num = miScanner.nextInt();

        switch (num) {
                        case 1:
                        System.out.print("Muy deficiente");
                        break;
                        case 2:
                        System.out.print("Deficiente");
                        break;
                        case 3:
                        System.out.print("Suficiente");
                        break;
                        case 4:
                        System.out.print("Notable");
                        case 5:
                        System.out.print("Sobresaliente");
                        break;
                        default:
                        System.out.print("Numero invalido");
                    }
                    miScanner.close();
}
}