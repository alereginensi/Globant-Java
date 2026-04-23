package metodos;
import java.util.*;
public class esPar2 {
    public static Scanner scan = new Scanner(System.in);
    public static void main(String[] args) {
        int numero = solicitarNumero();
        boolean bandera = esPar(numero);
        
        if (bandera == true ) {
            System.out.println("El numero "+numero+ " es par." );
        }else
            System.out.println("El numero "+numero+" es impar.");
            scan.close();
    }
    public static int solicitarNumero() {
        int num = (int) (Math.random() * 99 + 1);
        return num;
    }
    public static boolean esPar(int num) {
        boolean par = (num % 2 == 0);
        return par;
        }
    }
