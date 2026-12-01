package U2;


import java.util.Scanner;

public class DescuentosConTope {
    /*es como el de antes pero el dto tiene un tope de 200€*/


    static void main() {
        //declaracion del Scanner
        Scanner sc = new Scanner(System.in);
        /*El descuento total nunca debe ser mayor de 200€**/

        //declaracion de las variables
        int cuantos;
        double precioU;
        double precio=0;
        double dto=0;
        double total=0;
        double dto1=total*0.08;
        double dto2=total*0.05;
        double precio1=total-dto1;
        double precio2=total-dto2;


        //solicito los datos
        System.out.print("Cuantos articulos lleva->");
        cuantos = sc.nextInt();
        System.out.print("Cuanto vale cada uno->");
        precioU = sc.nextInt();
        String cliente;//limpio el buffer del scanner

        //comprobamos si es un cliente o no
        System.out.print("es usted cliente->");
        sc.nextLine();
        cliente = sc.nextLine();
        //pasamos le string de cliente al ternario es socio, ignorando las mayusculas, si es si ejecuta el
        Boolean socio=cliente.equalsIgnoreCase("si");
        //calculo el total

        precio=cuantos*precioU;
        if(precio<=100) {
            precio1 = precio;
            System.out.printf("tu coste final es de  " + "%.2f", precio);
        }
        if(socio==true && precio<=100) {
            precio1=precio-(precio*0.08);
            precio2=precio1-(precio1*0.05);
            System.out.printf("tu coste final es de  " +"%.2f",precio);
        }else {
            precio2=precio;
            System.out.println(precio2);
            System.out.printf("tu coste final es de  " + "%.2f", precio);
        }
    }

}
