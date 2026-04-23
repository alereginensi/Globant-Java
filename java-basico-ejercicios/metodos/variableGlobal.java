package metodos;

import java.util.Scanner;

public class variableGlobal {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Enter your name: ");
        String name = getName();
        System.out.println("Enter your age: ");
        int age = getAge();
        sc.close();
        printNameAndAge(name, age);
    }

    public static String getName() {
        return sc.nextLine();
    }

    public static int getAge() {
        return sc.nextInt();
    }

    public static void printNameAndAge(String name, int age) {
        System.out.println("Your name is " + name + " and your age is " + age);
    }
}