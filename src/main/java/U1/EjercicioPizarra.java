package U1;

import java.util.Scanner;

public class EjercicioPizarra {
    public EjercicioPizarra() {
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Quieres ir al cine? (s/n) -> ");
        String respuesta = sc.nextLine();
        respuesta = respuesta.toLowerCase();
        if (respuesta.equals("s")) {
            System.out.println("¿A qué hora quieres ir?");
        } else {
            System.out.println("\ud83e\udd72");
        }

    }
}
