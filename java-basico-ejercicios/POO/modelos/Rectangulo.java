package POO.modelos;

public class Rectangulo {
    private int ancho;
    private int alto;
    static int contadorRectangulos = 0;

    public Rectangulo() {
    }

    public Rectangulo(int ancho, int alto) {
        setAncho(ancho);
        setAlto(alto);
    }

    int area() {
        return this.ancho * this.alto;
    }

    int perimetro() {
        return 2 * (this.ancho + this.alto);
    }

    public int getAncho() {
        return ancho;
    }

    public void setAncho(int ancho) {
        if (ancho > 0) {
            this.ancho = ancho;
        }
    }

    public int getAlto() {
        return alto;
    }

    public void setAlto(int alto) {
        if (ancho > 0) {
            this.alto = alto;
        }
    }

    public void imprimirArea() {
        System.out.println("El area es: " + this.area());
    }

    public void imprimirPerimetro() {
        System.out.println("El perimetro es: " + this.perimetro());
    }

    public static int obtenerContadorRectangulos() {
        return Rectangulo.contadorRectangulos;
    }
}