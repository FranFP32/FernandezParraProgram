package U2;


import java.util.Scanner;


public class ContarBilletes {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int valor;
        int resto=0;
        System.out.println("Inserte la cantidad");
        valor = sc.nextInt();

        int billetes50=50;
        resto=valor%billetes50;
        int billetes=valor/billetes50;
        System.out.println("Billetes de 50 "+billetes);

        contarbilletes1(resto,valor);
        contarbilletes2(resto,valor);
        contarbilletes3(resto,valor);


    }

    static int contarbilletes1(int resto,int valor) {
        int billete20 = 20;
        billete20=valor%billete20;
        resto = valor % 20;
        billete20 = resto / billete20;
        System.out.println("Billetes de 20 "+billete20);
        System.out.printf("%d",billete20);

        return billete20;
    }
    static int contarbilletes2(int valor, int resto) {
        int billete10 = 10;
        billete10=valor%billete10;
        resto = valor % 10;
        billete10 = resto / billete10;
        System.out.println("Billetes de 10 "+billete10);
        return billete10;
    }
    static int contarbilletes3(int valor,int resto) {
        int billete5=5;
        billete5 = valor % billete5 ;
        resto =valor % 5;
        billete5 = resto / billete5;
        System.out.println("Billetes de 5 "+billete5);
        System.out.println("el resto es de "+resto);
        return billete5;
    }
}
