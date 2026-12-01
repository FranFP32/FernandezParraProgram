package U1a1_VideoExplicativo;
import java.util.Scanner;

public class Depurar_8 {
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
    static double bruto(int unidades, double precio) {
        double bruto=unidades*precio;
        return bruto;
    }

    static double descuento(double bruto, int unidades) {
        double dto=(unidades>=10)?(bruto*10)/100:0;
        return dto;
    }

    static double totalConIva(double bruto, double descuento) {
        double totalIva=(bruto-descuento)*1.21;
        return totalIva;
    }

    static String envio(double total) {
        String envio=(total>=50)?"Envio gratis":"Envio de pago";
        return envio;
    }

}
