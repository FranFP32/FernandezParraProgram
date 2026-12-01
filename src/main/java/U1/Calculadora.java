package U1;

import java.util.Scanner;

public class Calculadora {
    public Calculadora() {
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero con decimales");
        double num1 = sc.nextDouble();
        System.out.println("Introduce otro numero con decimales");
        double num2 = sc.nextDouble();
        double resultado = (double)0.0F;
        System.out.println("Elige la operacion a realizar \n 1. Suma \n 2. Resta \n 3.Multilicacion\n 4.Division \n 5.Modulo");
        int opcion = sc.nextInt();
        comprobacion(opcion, num1, num2, resultado);
    }

    public static void comprobacion(int opcion, double num1, double num2, double resultado) {
        String sol = "";
        if (1 <= opcion && opcion >= 5) {
            calcularSol(opcion, num1, num2, resultado);
        } else {
            String var10000 = "Opcion no valida";
        }

    }

    public static String calcularSol(int opcion, double num1, double num2, double resultado) {
        String sol = "";
        if (opcion == 1) {
            suma(num1, num2);
        }

        if (opcion == 2) {
            resta(num1, num2);
        }

        if (opcion == 3) {
            multiplica(num1, num2);
        }

        if (opcion == 4) {
            divide(num1, num2);
        }

        if (opcion == 5) {
            modulo(num1, num2);
        }

        return sol;
    }

    public static double suma(double num1, double num2) {
        double resultado = num1 + num2;
        return resultado;
    }

    public static double resta(double num1, double num2) {
        double resultado = num1 - num2;
        return resultado;
    }

    public static double multiplica(double num1, double num2) {
        double resultado = num1 * num2;
        return resultado;
    }

    public static double divide(double num1, double num2) {
        double resultado = num1 / num2;
        return resultado;
    }

    public static double modulo(double num1, double num2) {
        double resultado = num1 % num2;
        return resultado;
    }
}