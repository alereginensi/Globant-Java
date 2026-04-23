package BucleFor;

public class valorMin {
    
    public static void main(String[] args) {
        int[] arrEnteros = {-2000,5,-15,0,25,-154,589,23};
        int min = arrEnteros[0];

        for (int i = 1; i< arrEnteros.length; i++ ){
            if (min > arrEnteros[i]) {
                min = arrEnteros[i];
                
            }
        }

        System.out.println("El valor mínimo del arreglo es: " + min);
    }

}
