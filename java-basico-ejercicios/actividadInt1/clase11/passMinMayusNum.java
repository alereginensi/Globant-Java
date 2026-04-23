package actividadInt1.clase11;

import java.util.Random;
import java.util.Scanner;

public class passMinMayusNum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Ingrese un numero para tamaño de la contraseña");
        int A =sc.nextInt();
        char[] passWord = new char[A];
        String passWordString="";
        do{
        for ( int i=0; i<passWord.length;i++){      
            do {
            int B = random.nextInt(74) + 48; 
            passWord[i]= (char) B;   
            } while (!(Character.isDigit(passWord[i]) || Character.isUpperCase(passWord[i])|| Character.isLowerCase(passWord[i])));  
            
        }
        passWordString= String.valueOf(passWord);
    } while (!passWordString.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9]).+$"));
    System.out.println(passWordString);
    sc.close();        
    }
}