package clase6.clase9;
import java.util.Arrays;
public class compararArreglos {
    public static void main(String[] args) {
        int[] numeros1 = {1, 2, 3, 4, 5};
        int[] numeros2 = {6, 7, 8, 9, 10};
        boolean resp = Arrays.equals(numeros1, numeros2);

        if (resp == true) { 
            System.out.println("Los arreglos son iguales");
        } else if (resp == false) {
            System.out.println("Los arreglos son diferentes");
        }
    }
}
