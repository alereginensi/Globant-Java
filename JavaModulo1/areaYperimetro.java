import java.util.Scanner;

public class areaYperimetro {
    public static void main(String[] args) {
        Scanner miScanner = new Scanner(System.in);
        System.out.print("Ingresa la base: ");
        int baseRectangulo = miScanner.nextInt();

        System.out.print("Ingresa la altura: ");
        int alturaRectangulo = miScanner.nextInt();

        int perimetro = (baseRectangulo * 2) + (alturaRectangulo * 2);
        System.out.println("Perimetro del rectangulo: " + perimetro);

        int area = (baseRectangulo * alturaRectangulo);
        System.out.println("Area del rectangulo: " + area);
        miScanner.close();
    }
}
