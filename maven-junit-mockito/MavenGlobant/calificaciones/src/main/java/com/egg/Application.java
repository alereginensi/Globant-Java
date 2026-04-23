package com.egg;

import java.util.Scanner;

public class Application{
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Ingrese la nota");
       int nota = sc.nextInt(); 
       System.out.println( obtenerNota(nota));
    }

    public static String obtenerNota(int nota){
        switch(nota/10){
            case 0,1,2,3,4:return "F";           
            case 5 : return "F";
            case 6 : return "D";
            case 7 : return "C";
            case 8 : return "B";
            case 9 : return "A";
            case 10 : return "A";
        }
        return "F";
    }
}
