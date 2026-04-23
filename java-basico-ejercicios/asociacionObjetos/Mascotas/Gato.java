package Mascotas;

public class Gato extends Animal {
    
    public Gato(String nombre, int edad) {
        super(nombre, edad);
    }
    @Override
    public void dormir() {
        System.out.println("El gato esta durmiendo en el sofa");
    }
}
