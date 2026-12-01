package U3;

import java.util.Scanner;

public class U3Ej8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Inserte los lados de la primera figura:");
        Figura f1 = new Figura();
        int numLados1=sc.nextInt();
        f1.setNumLados(numLados1);
        System.out.println("De que color es la figura");
        String color = sc.next();
        f1.setColor(color);
        //figura 2
        Figura f2 = new Figura();
        System.out.print("Inserte el numero de lados de la segunda Figura:");
        int numLados2=sc.nextInt();
        f2.setNumLados(numLados2);
        System.out.println("De que color es la segunda Figura");
        String color2 = sc.next();
        f2.setColor(color2);


        //Comprobaciones
        //System.out.println("Figura1 "+f1.getNumLados()+", "+f1.getColor());
        //System.out.println("Figura2 "+f2.getNumLados()+", "+f2.getColor());
        //comparacion
        //Intento 1
        /*  if (f1.getNumLados()>f2.getNumLados()){
            if (f1.getColor().equals(f2.getColor())){
                System.out.println("La figura mayor es la figura 1 con "+f1.getNumLados()+" lados"+f1.getColor());
            }else{
                if (f1.getColor().equals(f2.getColor())){
                    System.out.println("Son del mismo color");
                }else {
                    System.out.println("No Son del mismo color");
                }
                System.out.println("La figura 1 es mas grande  pero son de distinto color");
            }
        }else if (f2.getNumLados()>f1.getNumLados()){
            if (f2.getColor().equals(f1.getColor())){
                System.out.println("La figura mayor es la figura dos con  "+f2.getNumLados()+" lados, "+f2.getColor());
                System.out.println("La figura 2 es mas grande pero no son del mismo color");
            }

        }else{
            System.out.println("Tienen el mismo numero de lados y son del mismo color");
        }*/
        if(f1.numLados==f2.numLados && f1.color.equals(f2.color)){
            System.out.println("Son iguales");
        }else{
            System.out.println("No son iguales");
        }
    }

}
