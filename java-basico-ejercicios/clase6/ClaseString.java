package clase6;
import java.util.Scanner;
public class ClaseString {

    public static void main(String[] args) {
        System.out.println("ingrese una palabra: ");
        Scanner miScanner = new Scanner(System.in); 
        String palabra = miScanner.nextLine();
        System.out.println("el largo de la palabra es: "+palabra.length());
    miScanner.close(); 
    }
    
}
