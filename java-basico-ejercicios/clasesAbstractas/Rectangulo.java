package clasesAbstractas;

public class Rectangulo extends Figura implements Dibujable {
    private double ancho;
    private double altura;

    @Override
    public double calcularArea() {
        double resultado = (ancho*altura);
        return resultado;
    }
    @Override
    public double calcularPerimetro() {
        double resultado = (ancho+altura)*2;
        return resultado;
    }
    public Rectangulo(double ancho, double altura) {
        this.ancho = ancho;
        this.altura = altura;
    }
    public double getAncho() {
        return ancho;
    }
    public void setAncho(double ancho) {
        this.ancho = ancho;
    }
    public Rectangulo() {
    }
    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }
    @Override
    public void dibujar() {
        for (int i = 0; i < (int) altura; i++) {
            for (int j = 0; j < (int) ancho; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

