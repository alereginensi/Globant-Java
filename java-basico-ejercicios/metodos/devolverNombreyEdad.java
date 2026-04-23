package metodos;

import java.util.Scanner;
public class devolverNombreyEdad {
    public static void main(String[] args) {

        Scanner myScanner = new Scanner(System.in);
        System.out.println("Ingresa el nombre");
        String nombre = myScanner.nextLine();
        System.out.println("Ingresa la edad");
        int edad = myScanner.nextInt();
        imprimirNombre(nombre, edad);
        myScanner.close();
    }

    public static void imprimirNombre (String nombre, int edad)
    {
        System.out.println("El nombre es:" +nombre +" y la edad es:" +edad);
      
    }    
}