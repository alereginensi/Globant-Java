package clase6;
import java.util.Scanner;
public class concatString {

    public static void main(String[] args) {
        System.out.println("ingrese su nombre y apellido: ");
        Scanner miScanner = new Scanner(System.in); 
        String nombre = miScanner.nextLine();
        String apellido = miScanner.nextLine();
        System.out.println("Su nombre completo es: "+nombre.concat(apellido));
    miScanner.close(); 
    }   
}