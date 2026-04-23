package actividadInt1.clase11;

import java.util.Scanner;

public class dibujarCuadrado {
    public static void main(String[] args) {
       Scanner sc =new Scanner(System.in);
       System.out.println("ingrese un numero");
       int N=sc.nextInt(); 
       String A;
       sc.close();
       for(int i=0;i<N;i++){
        System.out.print("*");
       }
       System.out.println("");

       for(int i=0;i<N-2;i++)
       {
        A="*";
        for(int j=0;j<N-2;j++){
           A=A.concat(" ");
        }
        A=A.concat("*");
        System.out.println(A);
       }

       for(int i=0;i<N;i++){
        System.out.print("*");
       }
    }
}
