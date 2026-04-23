package clase6;
import java.util.Scanner;
public class reemplazarChar {

    public class Actividad3 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la palabra");
        String texto = sc.nextLine();
    
    System.out.println("Ingrese un Caracter");
    char caracter1 = sc.next().charAt(0);
    
    System.out.println("Ingrese un Caracter");
    char caracter2 = sc.next().charAt(0);
    
    System.out.println(texto.replace(caracter1 , caracter2));
    sc.close();
    }
}
}   

