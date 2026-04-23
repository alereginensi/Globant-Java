package clase6;
import java.util.Scanner;

public class extraccionSubcadena{
public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    System.out.println("Ingrese la palabra");
    String texto= sc.nextLine();

    System.out.println("Ingrese el numero A");
    int A= sc.nextInt();

    System.out.println("Ingrese el numero B");
    int B= sc.nextInt();
    
    System.out.println(texto.substring(A,B));
    sc.close();
 }
}