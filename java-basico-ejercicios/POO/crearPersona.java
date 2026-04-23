package POO;

public class crearPersona {
    public static void main(String[] args) {
        Persona persona1 = new Persona("Juan", 20);
        persona1.imprimirDatos();
    }
}

// Persona
class Persona {
    String nombre;
    int edad;

    public Persona(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }

    public void imprimirDatos(){
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Edad: " + this.edad);
    }
}
