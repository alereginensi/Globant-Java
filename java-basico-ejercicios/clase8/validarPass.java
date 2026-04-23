package clase8;

import java.util.Scanner;

public class validarPass {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String respuesta = "";
        do{
            System.out.println("Ingrese la contrasena");
            respuesta  = sc.nextLine();

        } while (!respuesta.equals("secreto"));
        System.out.println("Contraseña correcta");
        sc.close();
    }
}
