package clase3;

import java.util.Scanner;

public class password {
    public static void main(String[] args) {
        //Contraseña predefinida
        String miPassword = "miPassword";
        
        //Entrada del usuario
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresar contraseña ");
        String newPassword = scanner.nextLine(); 
        
        //Validar contraseña
        if (newPassword.equals(miPassword)){
            System.out.println("Acceso concedido");  
        }else{
            System.out.println("Acceso denegado");  
        }

        scanner.close();
    }

}