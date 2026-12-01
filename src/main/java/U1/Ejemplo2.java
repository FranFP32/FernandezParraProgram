package U1;
import java.util.Scanner;

public class Ejemplo2 {
    public Ejemplo2() {
    }

    static void main() {
        System.out.println("Inserte precio");
        Scanner sc = new Scanner(System.in);
        double precio = sc.nextDouble();
        System.out.println("Es un libro");
        boolean esLibro = sc.nextBoolean();
        double total = esLibro ? precio * 1.04 : precio * 1.21;
        System.out.println("El precio es:" + total);
    }
}
