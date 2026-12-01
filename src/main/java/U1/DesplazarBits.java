package U1;


public class DesplazarBits {
    public DesplazarBits() {
    }

    static void main() {
        int num1 = 15;
        String binario = Integer.toBinaryString(num1);
        System.out.println("Original: " + num1 + " (Binario: " + binario + ")");
        System.out.println(Integer.toBinaryString(64));
        System.out.println(Integer.toBinaryString(66));
        int bit6 = num1 >> 5;
        int bit6limpio = bit6 & 2;
        System.out.println("b6 decimal:  " + bit6limpio + " , b6 binario: " + Integer.toBinaryString(bit6limpio));
        int bit1 = num1 << 5;
        int bit1limpio = bit1 & 64;
        System.out.println("b1 decimal: " + bit1limpio + " , b1 binario: " + Integer.toBinaryString(bit1limpio));
        int numlimpio = num1 & -67;
        System.out.println("número original \"limpio\": " + Integer.toBinaryString(numlimpio));
        int sol = numlimpio | bit6limpio;
        sol |= bit1limpio;
        System.out.println(sol);
        System.out.println(Integer.toBinaryString(sol));
    }
}
