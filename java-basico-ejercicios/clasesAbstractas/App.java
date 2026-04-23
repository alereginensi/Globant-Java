package clasesAbstractas;

public class App {
    public static void main(String[] args) {
        Figura circulo = new Circulo(5.0,3);
        Figura rectangulo = new Rectangulo(4.0, 6.0);
        Figura triangulo = new Triangulo(3.0, 4.0, 3.0, 4.0);

        System.out.println("Dibujo del círculo:");
        if (circulo instanceof Dibujable) {
            ((Dibujable) circulo).dibujar();
        }

        System.out.println("\nDibujo del rectángulo:");
        if (rectangulo instanceof Dibujable) {
            ((Dibujable) rectangulo).dibujar();
        }

        System.out.println("\nDibujo del triángulo:");
        if (triangulo instanceof Dibujable) {
            ((Dibujable) triangulo).dibujar();
        }
    }
}
