package U1;
import java.util.Scanner;

public class CondicionalEncadenado {
    public CondicionalEncadenado() {
    }

    static void main() {
        int n5 = 5;
        String cumple = n5 % 5 == 0 ? (n5 > 0 ? "si cumple las dos" : "No cumple>0") : (n5 > 0 ? "No cumple m5" : "No cumple");
        System.out.println(cumple);
        Scanner sc = new Scanner(System.in);
        System.out.print(" escribe un numero->: ");
        double num = sc.nextDouble();
        System.out.println("Tu numero es...." + num);
    }
}
