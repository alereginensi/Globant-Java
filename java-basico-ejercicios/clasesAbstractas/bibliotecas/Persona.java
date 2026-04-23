package clasesAbstractas.bibliotecas;

public class Persona {
    private String nombre;
    private String apellido;
    private Libro[] librosPedidos;
    private int cantLibrosPedidos;

    public Persona() {
    }

    public Persona(String nombre, String apellido, Libro[] librosPedidos, int cantLibrosPedidos) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.librosPedidos = librosPedidos;
        this.cantLibrosPedidos = cantLibrosPedidos;
    }

    public String getNombre() {

        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return this.apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Libro[] getLibrosPedidos() {
        return this.librosPedidos;
    }

    public void setLibrosPedidos(Libro[] librosPedidos) {
        this.librosPedidos = librosPedidos;
    }

    public void agregarLibro(Libro libro){
        librosPedidos[cantLibrosPedidos]= libro;
        cantLibrosPedidos +=1;
        System.out.println("Ud pidio el libro prestado : " + libro.getTitulo());
    }

    public void removerLibro(Libro libro){
        for (int i= 0; i < librosPedidos.length; i++) {
            if(librosPedidos[i].getTitulo().equals(libro.getTitulo())){
                librosPedidos[i]= null;
                cantLibrosPedidos -= 1; 
                System.out.println("Ud devolvio el libro: " + libro.getTitulo());
            }
            
        }
    }
}