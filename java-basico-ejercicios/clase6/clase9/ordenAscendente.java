package clase6.clase9;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;
public class ordenAscendente {
    public static void main(String[] args) {
        Integer[] numeros = new Integer [10];
        Random random = new Random();
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(100) + 1;
        }
        System.out.println(Arrays.toString(numeros));
        Arrays.sort(numeros, Collections.reverseOrder());
        System.out.println(Arrays.toString(numeros));
    }
}
