package U1;


import java.util.Scanner;

public class Main {
    public Main() {
    }

    static void main() {
        solicitar();
    }

    public static void solicitar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Inserte el digito original ->");
        int original = sc.nextInt();
        System.out.print("Inserte el digito a cambiar ->");
        int digito = sc.nextInt();
        System.out.print("Inserte el valor deseado-> ");
        int valor = sc.nextInt();
        moverDigitos(original, digito, valor);
    }

    public static void moverDigitos(int original, int digito, int valor) {
        System.out.println(Integer.toBinaryString(original));
        mascara2(original, digito, valor);
    }

    public static void mascara2(int original, int digito, int valor) {
        int mascara = 1;
        int mascara2 = mascara << digito;
        mascara3(original, digito, mascara2, valor);
    }

    public static int mascara3(int original, int mascara2, int valor, int digito) {
        int mascara3 = ~mascara2;
        opuesto(mascara3, original, valor, digito);
        return mascara3;
    }

    public static void opuesto(int mascara3, int original, int valor, int digito) {
        int opuesto = mascara3 & original;
        opuesto |= valor;
        System.out.println("resultado " + Integer.toBinaryString(opuesto));
    }
}
