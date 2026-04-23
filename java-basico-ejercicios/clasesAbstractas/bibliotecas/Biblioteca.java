package clasesAbstractas.bibliotecas;

public abstract class Biblioteca {
    public abstract int prestar();
    public abstract int devolver();
    public abstract void obtenerInformacion();
    public int cont;
    private Libro[] libros;

    public static void main(String[] args) {
        Biblioteca[] libros = new Libro[3];

        libros[0] = new Libro("shrek","alejandro",250,5);
        libros[1] = new Libro("holahola","pepe", 150,3);
        libros[2] = new Libro("lalal","jorge",10,1);
        
        for (int i = 0; i < libros.length; i++) {
            libros[i].obtenerInformacion();
        }  
    }
    public int getCont() {
        return cont;
    }
    public void setCont(int cont) {
        this.cont = cont;
    }

    public Libro agregarLibros(Libro libro){
        libros[cont] = libro;
        setCont(getCont() + 1);
        return libro;
        
    }
}
