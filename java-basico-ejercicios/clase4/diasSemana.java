package clase4;

import java.util.Scanner;

public class diasSemana {
        public static void main(String[] args) {
        Scanner miScanner = new Scanner(System.in);
        System.out.print("Ingresa un numero del 1 al 7: ");
        int num = miScanner.nextInt();

        switch (num) {
                        case 1:
                        System.out.print("Lunes");
                        break;
                        case 2:
                        System.out.print("Martes");
                        break;
                        case 3:
                        System.out.print("Miercoles");
                        break;
                        case 4:
                        System.out.print("Jueves");
                        case 5:
                        System.out.print("Viernes");
                        case 6:
                        System.out.print("Sabado");
                        case 7:
                        System.out.print("Domingo");
                        break;
                        default:
                        System.out.print("Numero invalido");
            }
            miScanner.close();
}
}
