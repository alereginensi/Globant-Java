package metodos;


import java.util.*;

public class multiplicar2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = pedirNumeros(sc);
        imprimirTablasMultiplicar(numeros);
        sc.close();
    }

    public static int[] pedirNumeros(Scanner sc) {
        int[] numeros = new int[3];
        for (int i = 0; i < 3; i++) {
            System.out.println("Ingrese el número " + (i + 1));
            numeros[i] = sc.nextInt();
        }
        return numeros;// Aca devuelvo un array tipo entero
    }

    public static void imprimirTablasMultiplicar(int[] numeros) {
        for (int i = 0; i < 3; i++) {
            System.out.println("Tabla de multiplicar del número " + numeros[i]);
            for (int j = 1; j <= 10; j++) {
                System.out.println(numeros[i] + " x " + j + " = " + numeros[i] * j);
            }
            System.out.println();// separador 
        }
    }



}

