import java.util.Scanner;

public class verificacionEdad {
        public static void main(String[] args) {
            Scanner miScanner = new Scanner(System.in);
            System.out.print("Ingres tu año de nacimiento: ");
            int añoNacimiento = miScanner.nextInt();
            final int ANIOACTUAL = 2024;
            int calculoEdad = ANIOACTUAL - añoNacimiento;
            System.out.println("Tu edad es: " + calculoEdad);
            System.out.println("Eres mayor de edad: "+(calculoEdad > 18));
miScanner.close();
}
}
