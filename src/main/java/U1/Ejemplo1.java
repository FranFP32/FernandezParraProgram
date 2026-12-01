package U1;


import java.util.Scanner;

public class Ejemplo1 {
    public Ejemplo1() {
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introdice un numero");
        int n = sc.nextInt();
        String Signo = n < 0 ? "Negativo" : (n > 0 ? "positivo" : "es cero");
        System.out.println(Signo);
    }
}
