package U3;

public class CodigoEjemplo {
    static void main() {
        Figura f1 = new Figura(3, "rojo");
        Figura f2 = f1;              // f2 apunta al MISMO objeto que f1
        f2.setColor("azul");
        System.out.println(f1.getColor());
        Figura f3=f1;
        f3.setColor("azul");
        System.out.println(f1.getColor());
    }
}
