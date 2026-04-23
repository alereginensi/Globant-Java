package Mascotas;

public class AplicationAnimales {
    public static void main(String[] args) {
        Gato Luna;
        Perro Apolo;
        Perro Zeus;
        Apolo = new Perro("Apolo", 11, "Boxer");
        Zeus = new Perro("Zeus", 11, "Labrador");
        Luna = new Gato("Luna", 4);
        Gato Pepe = new Gato("Pepe", 7);
        Perro Buddy = new Perro("Buddy", 3, "Golden Retriever");
        Gato Maine = new Gato("Maine Coon", 9);
        Animal [] array = {Apolo,Zeus,Luna,Pepe,Buddy,Maine};

        for (int i = 0; i < array.length; i++) {
            if(array[i] instanceof Perro){
                Perro doggo = (Perro)array[i];
                doggo.ladrar();
            }
            else{
                array[i].dormir();
            }      
        }
    }
}