package clasesAbstractas;

public class Triangulo extends Figura implements Dibujable{
    private double base;
    private double altura;
    private double lado2;
    private double lado3;

    @Override
    public double calcularArea() {
        double resultado = (base*altura)/2;
        return resultado;
    }
    @Override
    public double calcularPerimetro() {
        double resultado = base+lado2+lado3;
        return resultado;
    }
    public double getBase() {
        return base;
    }
    public void setBase(double base) {
        this.base = base;
    }
    public Triangulo(double base, double altura, double lado2, double lado3) {
        this.base = base;
        this.altura = altura;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }
    public Triangulo() {
    }
    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }
    public double getLado2() {
        return lado2;
    }
    public void setLado2(double lado2) {
        this.lado2 = lado2;
    }
    public double getLado3() {
        return lado3;
    }
    public void setLado3(double lado3) {
        this.lado3 = lado3;
    }
    @Override
    public void dibujar() {
        int alturaEntera = (int) Math.round(altura);
        for (int i = 1; i <= alturaEntera; i++) {
            // Imprimir espacios para centrar
            for (int j = 0; j < alturaEntera - i; j++) {
                System.out.print(" ");
            }
            // Imprimir los asteriscos
            for (int k = 0; k < 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
