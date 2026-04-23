package clasesAbstractas.bibliotecas;

public class Libro extends Biblioteca {
    private String titulo;
    private String autor;
    private int numeroDePaginas;
    private int cantidadEjemplares;
    
    public Libro() {
    }

    public Libro(String titulo, String autor, int numeroDePaginas, int cantidadEjemplares) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroDePaginas = numeroDePaginas;
        this.cantidadEjemplares = cantidadEjemplares;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getCantidadEjemplares() {
        return cantidadEjemplares;
    }

    public void setCantidadEjemplares(int cantidadEjemplares) {
        this.cantidadEjemplares = cantidadEjemplares;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNumeroDePaginas() {
        return numeroDePaginas;
    }

    public void setNumeroDePaginas(int numeroDePaginas) {
        this.numeroDePaginas = numeroDePaginas;
    }

    @Override
    public int prestar(){
        return (cantidadEjemplares-1);
    }
    @Override
    public int devolver(){
        return (cantidadEjemplares+1);
    }

    @Override
    public void obtenerInformacion(){
        System.out.println(" Titulo del libro: "+getTitulo()+ " Autor del libro: "+getAutor()+ " Numero de paginas: "+getNumeroDePaginas());
    }
}
