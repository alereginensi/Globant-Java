package clase6;
import java.util.Scanner;

public class busquedaCaracter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la palabra");
        String texto = sc.nextLine();

        System.out.println("Ingrese un Caracter");
        char caracter = sc.next().charAt(0);

        if (texto.indexOf(caracter) != -1) {
            System.out.println("La palabra contiene el caracter");
        }else{
            System.out.println("La palabra no lo contiene");
        }
        sc.close();
    }
}