package metodos;
import java.util.*;

public class califiaciones {
public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Ingrese su nota numerica");
        int nota = sc.nextInt();
        sc.nextLine();
        System.out.println("Su calificaion es " + obtenerNota(nota));

    }
    public static String obtenerNota (int Nota){
        String calificacion = "";
        switch ((90 <= Nota && Nota <= 100) ? 0 : (80 <= Nota && Nota <= 89) ? 1 : (70 <= Nota && Nota <= 79) ? 2 : (60 <= Nota && Nota <= 69) ? 3 : 4){
            case 0 -> calificacion = "A";
            case 1 -> calificacion = "B";
            case 2 -> calificacion = "C";
            case 3 -> calificacion = "D";
            case 4 -> calificacion = "F";
        }
        return calificacion;
    }
}
