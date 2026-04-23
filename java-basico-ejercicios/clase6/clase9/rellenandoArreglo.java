package clase6.clase9;
import java.util.Scanner;
import java.util.Arrays;

public class rellenandoArreglo {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("ingresa el tamano del array");
        int tamano = sc.nextInt();
        System.out.println("ingresa un numero para rellenar el array");
        int num = sc.nextInt();

        int[] arreglo = new int[tamano];

        Arrays.fill(arreglo, num);

        System.out.println(Arrays.toString(arreglo));
        sc.close();
    }
}
