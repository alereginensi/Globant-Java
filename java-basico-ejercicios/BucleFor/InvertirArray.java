package BucleFor;

public class InvertirArray {
    public static void main(String[] args) {
        int[] array = {23,343,5,6,8,5,3,2};
        int[] arrayInverso = new int[array.length]; 
        for (int i = (array.length-1); i >= 0 ; i--){
            arrayInverso[i]=array[(array.length-1)-i];
        }
        System.out.print("Su arreglo inverso es: {");
        for (int i = 0; i < (array.length-1); i++){
            System.out.print(arrayInverso[i]+",");
        }
        System.out.print(arrayInverso[array.length-1]+"}");
    }
}