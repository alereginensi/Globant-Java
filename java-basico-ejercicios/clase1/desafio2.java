package clase1;
import java.util.Scanner;

public class desafio2 {
    
    public static void main(String[] args) {
        Scanner newScanner = new Scanner(System.in);

        System.out.println("Ingrese dos numeros");

        int num1 = newScanner.nextInt();
        int num2 = newScanner.nextInt();

        System.out.println("Elija que operación quiere realizar en minusculas");
        System.out.println("A.Suma");
        System.out.println("B.Resta");
        System.out.println("C. Multiplicación");
        System.out.println("D. División");
        newScanner.nextLine();
        String operacionElegida = newScanner.nextLine();

        double resultado;

        resultado = operacionElegida.equals("a") ? num1 + num2 :
            operacionElegida.equals("b") ? num1 - num2 :
            operacionElegida.equals("c") ? num1 * num2 :
            operacionElegida.equals("d") ? num1 / num2 : 0;

        // switch (operacionElegida) {
        //     case "a":
        //         resultado= num1+num2;
        //         break;
        //     case "b":
        //         resultado = num1-num2;
        //         break;
        //     case "c":
        //         resultado = num1*num2;
        //         break;
        //     case "d":
        //         resultado = num1/num2;
        // }
       System.out.println("El resultado es: " + resultado);
       newScanner.close();

    }
}