package metodos;

import java.util.Scanner;

public class multiplicar {

    public static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        
        int numero = pedirNumero();

        imprimirTablaMultiplicar(numero);
    }


    public static int pedirNumero(){
        System.out.println("Ingrese un numero: ");
        return teclado.nextInt();

    }

    public static void imprimirTablaMultiplicar(int numero){
        for(int i=1; i <=10 ; i++){
            System.out.println(i + " * "+ numero + " = " + numero*i);

        }

    }
}
