package clase3;

import java.util.Scanner;

public class Dto {
    public static void main(String[] args) {
        System.out.println("Ingrese el precio del producto: "); //ingresa el Precio
        Scanner sc = new Scanner(System.in);
        float precio = sc.nextFloat();
        sc.close();

        if (precio >= 100){ System.out.println("Tiene dto y su precio es de: "+(precio*0.9));}
        else { System.out.println("No tiene dto, su precio es de: " +precio);}
    }

}
