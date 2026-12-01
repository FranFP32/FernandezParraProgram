package U1;
import java.util.Scanner;

public class PracticasScanner {
    public PracticasScanner() {
    }

    static void main() {
        new Scanner(System.in);
        boolean a = Boolean.parseBoolean("true");
        boolean b = Boolean.parseBoolean("TRUE");
        boolean c = Boolean.parseBoolean("si");
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        int numero = Integer.parseInt(" 12 ".trim());
        System.out.println(numero);
        int numeroGrande = Integer.parseInt("3000000000");
        System.out.println(numeroGrande);
    }
}
