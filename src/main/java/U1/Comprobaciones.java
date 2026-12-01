package U1;

import java.util.Scanner;

public class Comprobaciones {
    public Comprobaciones() {
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        String clave = "acceso concedido";
        System.out.print("Ingrese la clave-> ");
        String intento = sc.nextLine();
        String mensaje = intento.trim().isEmpty() ? " No puede estar Vacio" : (intento.trim().length() != clave.length() ? "la longitud esta mal " : (intento.equals(clave) ? "Funciona " : "todo mal"));
        System.out.println(mensaje);
    }
}
