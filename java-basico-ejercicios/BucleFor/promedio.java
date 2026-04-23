package BucleFor;

public class promedio {
    public static void main(String[] args) {
        float[] arreglo = new float[20];
        float suma = 0f;

        for (int i = 0; i < arreglo.length; i++){
            arreglo[i] = (float) (Math.random()*100);
            System.out.println(arreglo[i]);
        }
        
        for (float num : arreglo ){
            suma = suma + num;
        }
        System.out.println("La sumatoria de los elementos del arreglo es igual a: " + suma + " y el promedio es " + suma/arreglo.length);
    }
}