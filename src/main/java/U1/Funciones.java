package U1;


import java.util.Scanner;

public class Funciones {
    public Funciones() {
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un número con decimales");
        double num1 = sc.nextDouble();
        System.out.println("Introduce otro número con decimales");
        double num2 = sc.nextDouble();
        System.out.println("Elige operación a realizar: ");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");
        int opcion = sc.nextInt();
        double resultado = (double)0.0F;
        resultado = opcion == 1 ? suma(num1, num2) : resultado;
        resultado = opcion == 2 ? resta(num1, num2) : resultado;
        resultado = opcion == 3 ? multiplicacion(num1, num2) : resultado;
        resultado = opcion == 4 ? division(num1, num2) : resultado;
        System.out.println("El resultado de la operación es: " + resultado);
    }

    public static double suma(double num1, double num2) {
        return num1 + num2;
    }

    public static double resta(double num1, double num2) {
        return num1 - num2;
    }

    public static double multiplicacion(double num1, double num2) {
        return num1 * num2;
    }

    public static double division(double num1, double num2) {
        return num1 / num2;
    }
}
