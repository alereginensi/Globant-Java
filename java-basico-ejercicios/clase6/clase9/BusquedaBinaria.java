package clase6.clase9;

import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;

public class BusquedaBinaria {

    public static void main(String[] args) {
        Integer[] numeros = new Integer [10];
        Random random = new Random();

        for (int i = 0; i < numeros.length; i++) {
        numeros[i] = random.nextInt(10) + 1;
        }
    
        Arrays.sort(numeros);
        System.out.println(Arrays.toString(numeros));
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un numero del 1 al 10 para buscar");
        int num = sc.nextInt();

        
        int indice = Arrays.binarySearch(numeros, num); 


        if (indice >= 0) {
        System.out.println("El valor " + num + " se encuentra en el índice: " + indice);
        } else {
        System.out.println("El valor " + num + " no está presente en el arreglo.");
        }
        sc.close();
    }
}
