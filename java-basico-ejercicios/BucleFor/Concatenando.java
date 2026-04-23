package BucleFor;

public class Concatenando {
    public static void main(String[] args) {

        String[] nombres = {"Hoy","es","un","gran","día!"};
        String frase = "";

        for(String nombre : nombres){
            frase = frase + nombre + " ";
        }

        System.out.println(frase.trim());
    }

}