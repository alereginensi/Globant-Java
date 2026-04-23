package POO;
import java.util.*;
import POO.modelos.Rectangulo;

public class Main {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int opcion = 0;
    Rectangulo[] rectangulosCreados = new Rectangulo[0];
    int indiceArreglo = 0;
    do{
        System.out.println("1. Crear Rectangulo");
        System.out.println("2. Imprimir area de rectangulo");
        System.out.println("3. Imprimir perimetro de rectangulo");
        System.out.println("4. Obtener total de rectangulos creados");
        System.out.println("5. Salir");
        System.out.println("Seleccione una opcion: ");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1 -> {
                // Copia y aumentar el tamaño del array
                rectangulosCreados = Arrays.copyOf(rectangulosCreados, indiceArreglo + 1);

                System.out.println("Ingrese el ancho del rectangulo: ");
                int ancho = sc.nextInt();
                System.out.println("Ingrese el alto del rectangulo: ");
                int alto = sc.nextInt();
                Rectangulo rectangulo = new Rectangulo(ancho, alto);

                // Como acceder al ultimo indice del arreglo
                // rectangulosCreados[rectangulosCreados.length - 1] = rectangulo;
                rectangulosCreados[indiceArreglo] = rectangulo;

                // Aumentar el indice
                indiceArreglo++;

            }
            case 2 -> {
                for (int i = 0; i < rectangulosCreados.length; i++) {
                    rectangulosCreados[i].imprimirArea();
                }
                // for(Rectangulo rectangulo : rectangulosCreados){
                // rectangulo.imprimirArea();
                // }
            }
            case 3 -> {
                for (int i = 0; i < rectangulosCreados.length; i++) {
                    rectangulosCreados[i].imprimirPerimetro();
                }
                // for(Rectangulo rectangulo : rectangulosCreados){
                // rectangulo.imprimirPerimetro();
                // }
            }
            case 4 -> {
                System.out.println("El total de rectangulos creados es: " + Rectangulo.obtenerContadorRectangulos());
            }
            case 5 -> {
                System.out.println("Saliendo del programa...");
            }
        }
    } while (opcion != 5);
    sc.close();
}
}