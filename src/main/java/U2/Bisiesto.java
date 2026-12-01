package U2;

import java.util.Scanner;

public class Bisiesto {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int annio;
        System.out.println("Dime el año");
        annio=sc.nextInt();
        if (annio%4==0 ||annio%400==0) {
            System.out.println("si es bisiesto");
        }else{
            System.out.println("no es bisiesto");
        }
    }
}
