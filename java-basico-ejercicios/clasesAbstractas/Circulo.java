package clasesAbstractas;

public class Circulo extends Figura implements Dibujable {
    private double radio;
    private double diametro;

    
    public Circulo() {
    }
    public Circulo(double radio, double diametro) {
        this.radio = radio;
        this.diametro = diametro;
    }
    public double getRadio() {
        return radio;
    }
    public void setRadio(double radio) {
        this.radio = radio;
    }
    public double getDiametro() {
        return diametro;
    }
    public void setDiametro(double diametro) {
        this.diametro = diametro;
    }
    @Override
    public double calcularArea() {
        double resultado = Math.PI * (radio*radio);
        return resultado;
    }
    @Override
    public double calcularPerimetro() {
        double resultado = Math.PI*diametro;
        return resultado;
    }
    @Override
    public void dibujar() {
        int radioEntero = (int) Math.round(radio);
        for (int y = -radioEntero; y <= radioEntero; y++) {
            for (int x = -radioEntero; x <= radioEntero; x++) {
                if (x * x + y * y <= radioEntero * radioEntero) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
