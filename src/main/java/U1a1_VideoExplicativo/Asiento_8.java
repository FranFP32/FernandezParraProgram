package U1a1_VideoExplicativo;

import java.util.Scanner;

public class Asiento_8 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int fila;
        char letra;
        System.out.println("Ingrese la fila de su asiento");
        fila= sc.nextInt();
        System.out.println("Ingrese la letra de su asiento");
        letra=sc.next().toUpperCase().charAt(0);
        //almacenamos letra, la transformamos a mayusculas y tomamos el char en la pos 0

        System.out.printf("Fila %d,Asiento %c, %s, %s %n",fila, letra, posicion(letra),zona(fila));
    }
    static boolean esVentana(char letra){
        boolean esVentana=(letra=='A'||letra=='F');
        return esVentana;
    }
    static String posicion(char letra){
        String posicion=(esVentana(letra))?"Ventana":
                (letra=='C'||letra=='D')?"Pasillo":"Centro";
        return posicion;
    }
    static String zona(int fila){
        String zona=(fila<=5)?"Business":
                (fila<=25)?"Turista":"Cola";
        return zona;

    }
}