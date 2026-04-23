package clasesAbstractas.bibliotecas;

public class App {
    public static void main(String[] args) {
        ItemBiblioteca[] revistas = new Revista[3];

        revistas[0] = new Revista(45,3,"pepe");
        revistas[1] = new Revista(33,10,"hola hola");
        revistas[2] = new Revista(1,8,"arbol");
        
        for (int i = 0; i < revistas.length; i++) {
            revistas[i].obtenerInformacion();
        }  
    }
}
