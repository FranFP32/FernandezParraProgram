package U3;

import java.awt.*;

public class U3Ej5 {
    static void main() {
        Figura f1=new Figura();
        Figura f2=new Figura();
        f1.setNumLados(5);
        f1.setColor("Rojo");
        f2.setNumLados(6);
        f2.setColor("Rojo");
        Figura f3=new Figura();
        f3.setNumLados(0);
        f3.setColor("Rosa");



        System.out.println("Este esta es una figura de  "+f1.getNumLados()  +" de color "+ f1.getColor());
        System.out.println("Esta figua tienen  "+f2.getNumLados()  +" de color "+ f2.getColor());
        System.out.println(f3.getNumLados()+" "+f3.getColor());
    }


}
