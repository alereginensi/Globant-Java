package clasesAbstractas.bibliotecas;

public class Revista extends ItemBiblioteca {
    private int nroEdicion;
    private int cantidadEjemplares;
    private String nombreRevista;
    
    public Revista() {
    }

    public Revista(int nroEdicion, int cantidadEjemplares, String nombreRevista) {
        this.nroEdicion = nroEdicion;
        this.cantidadEjemplares = cantidadEjemplares;
        this.nombreRevista = nombreRevista;
    }

    public int getNroEdicion() {
        return nroEdicion;
    }

    public void setNroEdicion(int nroEdicion) {
        this.nroEdicion = nroEdicion;
    }

    public int getCantidadEjemplares() {
        return cantidadEjemplares;
    }

    public void setCantidadEjemplares(int cantidadEjemplares) {
        this.cantidadEjemplares = cantidadEjemplares;
    }

    public String getNombreRevista() {
        return nombreRevista;
    }

    public void setNombreRevista(String nombreRevista) {
        this.nombreRevista = nombreRevista;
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
        System.out.println(" Titulo de la revista: "+getNombreRevista()+ " Cantidad de revistas: "+getCantidadEjemplares()+ " Edicion numero: "+getNroEdicion());
    }
}
