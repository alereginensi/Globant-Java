package actividadInt1.clase11;

import java.util.Scanner;

public class GraficoBarras {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Ingrese cuatro números entre 1 y 20: ");
        int[] valores = new int[4];

        for (int i = 0; i < 4; i++) {
            valores[i] = scn.nextInt();
            if (valores[i] < 1 || valores[i] > 20) {
                System.out.println("El número debe estar entre 1 y 20");
                i--;
            }
        }

        scn.close();
        for (int i = 0; i < valores.length; i++) {
            System.out.println(valores[i] + "*".repeat(valores[i]));
        }
    }
}
