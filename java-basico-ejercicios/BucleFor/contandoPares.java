package BucleFor;

public class contandoPares {
    public static void main(String[] args) {
        int[] arr = new int [10];
        for (int i = 0; i < 10; i++){
            arr[i] =  (int)(Math.random() * 100);
        }
        for (int num : arr) {
            System.out.println("El valor es: " + num);
        }
        int cont = 0;
        for (int num : arr) {
            if (num % 2 == 0){
                cont = cont + 1;
            }
        }
        System.out.println("La  cantidad de pares es: " + cont);

}
}
