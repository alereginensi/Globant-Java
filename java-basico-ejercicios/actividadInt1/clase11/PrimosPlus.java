package actividadInt1.clase11;

import java.util.Arrays;
import java.util.Scanner;

public class PrimosPlus {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Ingrese el número de primos deseado");
        int num = scn.nextInt();
        int[] primos = new int[num];
        int count = 0;
        int referencia = 2;
        while (count < num) {
            if(esPrimo(referencia)) {
                primos[count] = referencia;
                count++;
            }
            referencia++;
        }
        System.out.printf("%s\n", Arrays.toString(primos));
        scn.close();
    }

    static boolean esPrimo(int n) {
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
