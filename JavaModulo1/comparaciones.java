import java.util.Scanner;

public class comparaciones {
    public static void main(String[] args) {
        Scanner miScanner = new Scanner(System.in);
        System.out.print("Ingresa el numero a: ");
        int a = miScanner.nextInt();
        
        System.out.print("Ingresa el numero b: ");
        int b = miScanner.nextInt();
        System.out.println("El numero " +a+ " es mayor "+b+ " ? = "+(a > b));
        System.out.println("El numero " +a+ " es distinto de "+b+ " ? = "+(!a = b));
        System.out.println("El numero " +a+ " es divisible entre 2 ? = "+(a / 2 == 0));

        System.out.print("Ingresa el numero c: ");
        int c = miScanner.nextInt();
        
        System.out.print("Ingresa el numero d: ");
        int d = miScanner.nextInt();
    
        System.out.println("El numero " +a+ " es mayor a "+b+ " y el numero " +c+" es mayor "+d+" ? = "+(a > b & c > d));
        System.out.println("El numero " +a+ " es mayor a "+b+ " o el numero " +c+" es mayor "+d+" ? = "+(a > b | c > d));
miScanner.close();
}
}