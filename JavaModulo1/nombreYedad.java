import java.util.Scanner;
public class nombreYedad {
    public static void main(String[] args) {
        Scanner miNombre = new Scanner(System.in);
        System.out.print("Ingresa tu nombre: ");
        String nombre = miNombre.nextLine();

        Scanner miEdad = new Scanner(System.in);
        System.out.print("Ingresa tu edad: ");
        int numero = miEdad.nextInt();

        System.out.print("Tu nombre es " +nombre+ " y ");
        System.out.println("tu edad es " +numero);

miNombre.close();
miEdad.close();
}
}