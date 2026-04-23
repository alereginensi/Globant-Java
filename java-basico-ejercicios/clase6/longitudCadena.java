package clase6;
import java.util.Scanner;

public class longitudCadena {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Ingrese la palabra");
        String texto= sc.nextLine();
        //String texto2 = texto.replaceAll("\\s+", "");
        System.out.println("La cantidad de letras de la palabra es: "+((texto.replace(" ","")).length()));
        sc.close();

     }
    
}