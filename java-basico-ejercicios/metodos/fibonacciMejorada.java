package metodos;

import java.util.Scanner;

public class fibonacciMejorada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese la posicion para buscar");
        int posicion = sc.nextInt();

        int resultado = buscarPosicion(posicion);

        System.out.println(resultado);
        sc.close();

    }

    public static int buscarPosicion(int numero) {

        if (numero == 1) {
            return 0;
        } else if (numero == 2 || numero == 3) {
            return 1;
        } else {
            return buscarPosicion(numero - 1) + buscarPosicion(numero - 2);

        }

    }

}

//0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597
