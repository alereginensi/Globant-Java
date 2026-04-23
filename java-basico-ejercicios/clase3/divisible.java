package clase3;
//En esta actividad, escribirás un programa que solicite al usuario un número y determine si es divisible por 5, por 3, por ambos o por ninguno. El resultado se mostrará en pantalla.
import java.util.Scanner;
public class divisible {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Ingresa un numero entero: ");
        int num = myScanner.nextInt();

        if (num % 5 == 0 && num % 3 != 0){
            System.out.println("Es divisible entre 5");
        } else if (num % 3 == 0 && num % 5 != 0 ) {
            System.out.println("Es divisible entre 3");
        } else if (num % 5 == 0 && num % 3 == 0) {
            System.out.println("Es divisible entre 5 y entre 3");
        } else {
            System.out.println("No es divisible entre 5 ni 3");
        }
        myScanner.close();
    }   
}
