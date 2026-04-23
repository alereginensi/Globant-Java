package actividadInt1.clase11;

import java.util.InputMismatchException;
import java.util.Arrays;
import java.util.Scanner;

public class ManipulandoOraciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op;
        String frase = "Hola que tal mi nombre es Lucas y este es mi curso de programacion.";
        System.out.println("Ingrese una opcion");
        System.out.println("1.Crear oración o Borrar oración");
        System.out.println("2.Cantidad de caracteres de la oración");
        System.out.println("3.Cantidad de palabras de la oración");
        System.out.println("4.Mostrar palabras ordenadas alfabéticamente");
        System.out.println("5.Ingresar un número y devolver la palabra correspondiente");
        System.out.println("6.Buscar palabra dentro de la oración");
        System.out.println("7.Modificar palabra dentro de la oración");
        System.out.println("8.Agregar contenido a la oración");
        System.out.println("9.Salir");
        int total = 0;
        try {
            do {
                op = sc.nextInt();
                switch (op) {
                    case 1:
                        if (frase.isEmpty()) {
                            System.out.println("Crear oracion :");
                            frase = sc.next();
                        } else {
                            System.out.println("Borrar oracion");
                            frase = "";
                        }
                        break;
                    case 2:
                        int cont = 0;
                        for (int i = 0; i < frase.length(); i++){
                            cont++;
                        }
                        System.out.println("La cantidad de caracteres en la oracion es : "+cont);
                        break;
                    case 3:
                        if (!frase.isEmpty()) {
                            for (int i = 0; i < frase.length() - 1; i++) {
                                if (frase.charAt(i) == ' ' && frase.charAt(i + 1) != ' ') {
                                    total++;
                                }
                            }
                            total++; // Contar la primera palabra
                        }
                        System.out.println("Cantidad de palabras: " + total);
                        break;
                    case 4:
                    System.out.println("Opción 4: Mostrar palabras ordenadas alfabéticamente");
                    int contPalabras = 0;
                        
                    for (int i = 0; i < frase.length(); i++){
                        if (frase.charAt(i) == ' ' || i == frase.length()-1 ){
                            contPalabras++;
                        }
                    }

                    String[] ordenAlfa = new String[contPalabras];
                    int j = 0;

                    for (int i = 0; i < contPalabras; i++){
                        String palabra = "";
                        for (int k = j; k < frase.length(); k++){
                            char posicionFor = frase.charAt(k);
                            if (posicionFor != ' '){
                                palabra = palabra + frase.charAt(k);
                            j = k +1;
                            } else {
                                j = k + 1;
                                k = frase.length();
                                
                            }
                            
                            
                        }
                         
                        ordenAlfa[i] = palabra;
                    }

                    Arrays.sort(ordenAlfa);
                    System.out.println("El orden de las palabras es: " + Arrays.toString(ordenAlfa));
                        break;
                    case 5:
                        System.out.println("Opcion 5");
                        break;
                    case 6:
                        System.out.println("Opcion 6");
                        break;
                    case 7:
                        System.out.println("Opcion 7");
                        break;
                    case 8:
                        System.out.println("Opcion 8");
                        break;
                    default:
                        if (op != 9)
                            // System.out.println("Opcion invalida");
                            break;
                }
            } while (op != 9);
        } catch (InputMismatchException e) {
            System.out.println("No se ingreso un numero");
        } finally {
            sc.close();
        }
    }
}
