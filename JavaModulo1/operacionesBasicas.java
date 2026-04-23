import java.util.Scanner;

public class operacionesBasicas {
public static void main(String[] args) {

Scanner miNumero = new Scanner(System.in);
        
System.out.print("Ingresa el numero a: ");
int a = miNumero.nextInt();

System.out.print("Ingresa el numero b: ");
int b = miNumero.nextInt();

int suma = a + b;
System.out.println("Suma: " + suma);

int resta = a - b;
System.out.println("Resta: " + resta);

int multiplicacion = a * b;
System.out.println("Multiplicación: " + multiplicacion);

int division = a / b;
System.out.println("División: " + division);

int modulo = a % b;
System.out.println("Módulo: " + modulo);

miNumero.close();
    }
}
