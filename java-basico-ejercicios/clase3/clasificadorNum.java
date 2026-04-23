package clase3;
import java.util.Scanner;
public class clasificadorNum {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Ingrese una calificacion entre 0 y 100: ");
        int calificacion = myScanner.nextInt();

        if (calificacion >= 90 && calificacion <= 100){
            System.out.println("A");
        } else if (calificacion >= 80 && calificacion <= 89) {
            System.out.println("B");
        } else if (calificacion >= 70 && calificacion <= 79) {
            System.out.println("C");
        } else if (calificacion >= 60 && calificacion <= 69) {
            System.out.println("D");
        } else if (calificacion > 0 && calificacion < 60) {
            System.out.println("F");
        } else {
            System.out.println("Valor Incorrecto");
        } 

        myScanner.close();
    }

    
}