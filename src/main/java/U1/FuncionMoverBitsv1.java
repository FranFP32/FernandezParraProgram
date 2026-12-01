package U1;

import java.util.Objects;

public class FuncionMoverBitsv1 {
    public FuncionMoverBitsv1() {
    }

    public class Main {
        public Main() {
            Objects.requireNonNull(FuncionMoverBitsv1.this);
            super();
        }

        static void main() {
            cambiarBits(7, 1, 0);
        }

        public static void cambiarBits(int original, int posicion, int valor) {
            int mascara = 1 << posicion;
            int var10000 = original << posicion;
            int b1limpio = original & ~mascara;
            int solucion = b1limpio | b1limpio;
            System.out.println("Solucion en binario " + Integer.toBinaryString(solucion));
            System.out.println("Solucion en decimal " + Integer.parseInt(String.valueOf(solucion)));
        }
    }
}
