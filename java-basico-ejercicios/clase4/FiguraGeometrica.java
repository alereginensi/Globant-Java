package clase4;

import java.util.Scanner;

// Mediante una estructura switch, desarrollarás un programa que pida al usuario ingresar un número del 1 al 3 
// para seleccionar una figura geométrica: 1 para círculo, 2 para cuadrado y 3 para triángulo. 
//Después, solicitará al usuario los datos necesarios para calcular el área de la figura seleccionada. Estos datos serán:
// Para el círculo: el radio.
// Para el cuadrado: el lado.
// Para el triángulo: la base y la altura.
// Finalmente, el programa mostrará en pantalla el área correspondiente a la figura seleccionada.

public class FiguraGeometrica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("Ingrese un valor del 1 al 3 para elegir una figura geometrica: ");
            System.out.println("1. Circulo");
            System.out.println("2. Cuadrado");
            System.out.println("3. Triangulo");
            opcion = scanner.nextInt();
        } while (opcion < 1 || opcion > 3);
        double area = switch (opcion) {
            case 1 ->  {
                System.out.println("Ingrese el radio del Circulo: ");
                double radio = scanner.nextDouble();
                double total = Math.PI * radio * radio;
                yield total;
            }
            case 2 -> {
                    System.out.println("Ingrese el lado del cuadrado: ");
                double lado = scanner.nextDouble();
                double total = lado*lado;
                yield total;
            }
            case 3 -> {
                    System.out.println("Ingrese base del triangulo: ");
                double base = scanner.nextDouble();
                    System.out.println("Ingrese altura del triangulo: ");
                double altura = scanner.nextDouble();
                double total = (base*altura)/2;
                yield total;
            }
            default -> -1;
        };
        System.out.println("EL area es: "+Math.round(area*100.0)/100.0);

        scanner.close();
    }
}