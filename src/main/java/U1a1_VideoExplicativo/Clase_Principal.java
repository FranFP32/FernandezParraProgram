package U1a1_VideoExplicativo;

import java.util.Scanner;

public class Clase_Principal {
    static double bruto(int unidades, double precio) {
        return unidades * precio;
    }

    static double descuento(double bruto, int unidades) {
        return unidades > 10 ? bruto * 10 / 100 : 0;
    }

    static double totalConIva(double bruto, double descuento) {
        return bruto - descuento * 1.21;
    }

    static String envio(double total) {
        return total >= 50 ? "Envío de pago" : "Envío gratis";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int unidades = sc.nextInt();
        double precio = sc.nextDouble();
        double b = bruto(unidades, precio);
        double d = descuento(b, unidades);
        double total = totalConIva(b, d);
        System.out.printf("Bruto: %.2f €%n", b);
        System.out.printf("Descuento: %.2f €%n", d);
        System.out.printf("Total con IVA: %.2f €%n", total);
        System.out.println(envio(total));
    }
}
