package clase4;

/*
Calculadora de Área y Perímetro:

Implementando el uso de la estructura "switch expression", solicita al usuario que elija entre una de las siguientes dos figuras geométricas:
Opción 1: "Circulo"
Opción 2: "Rectangulo"

Según la figura seleccionada, deberás solicitar que ingrese los valores necesarios para calcular el área o el perímetro de cada figura:
Para el Círculo: Solicita el valor del radio, ya que PI es una constante.
Para el Rectángulo: Solicita el valor de la base y de la altura.

Dentro de la opción elegida, permite al usuario seleccionar si desea conocer el área o el perímetro de dicha figura.
Realiza los cálculos necesarios y muestra el resultado por consola junto con un mensaje adecuado.
*/
import java.util.Scanner;

public class areaYperimetro {
  public static void main(String[] args) {
    Scanner mySc = new Scanner(System.in);
    System.out.println("Bienvenido. Por favor elija una de las siguientes 2 figuras: ");
    System.out.println("Opción 1: Circulo");
    System.out.println("Opción 2: Rectangulo");
    int opcionFigura = mySc.nextInt();
    System.out.println("Ahora elija que calculo desea hacer: ");
    System.out.println("Opción 1: Area");
    System.out.println("Opción 2: Perimetro");
    int opcionCalculo = mySc.nextInt();
    double resultado = switch (opcionFigura) {
      case 1 -> {
        System.out.println("Por favor ingresa el valor del radio del circulo");
        double radio = mySc.nextDouble();
        if (opcionCalculo == 1) {
          yield Math.PI * radio * radio;
        } else if (opcionCalculo == 2) {
          yield Math.PI * radio * 2;
        } else {
          System.out.println("No tenemos ese calculo disponible. Digitar 1 para area y 2 para perimetro");
          yield -1;
        }
      }
      case 2 -> {
        System.out.println("Por favor ingresa el valor de la base del rectangulo");
        double base = mySc.nextDouble();
        System.out.println("Por favor ingresa el valor de la altura del rectangulo");
        double altura = mySc.nextDouble();
        if (opcionCalculo == 1) {
          yield base * altura;
        } else if (opcionCalculo == 2) {
          yield (base * 2) + (altura * 2);
        } else {
          System.out.println("No tenemos ese calculo disponible. Digitar 1 para area y 2 para perimetro");
          yield -1;
        }
      }
      default -> {
        System.out.println("Opcion incorrecta. Selecciona entre 1 o 2");
        yield -1;
      }
    };
    System.out.println("El resultado es: " + resultado);
    mySc.close();
  }
}