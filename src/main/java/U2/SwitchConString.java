package U2;

import java.util.Scanner;
//Ejercicio del Asiento_8//
public class SwitchConString {
    /*preguntamos ¿Comida?
     * y en el switch ponemos patatas -> si me gusta ; alcachofas-> ni fu ni fa; macarrones->con tomatico; sushi-> de salmon*/
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Que comida te gusta: \n patatas \n alcachofas \n macarrones \n shushi \n Seleccione su comida");
        String comida=sc.nextLine();
        comida=comida.toLowerCase();
        switch (comida){
            case "patatas"-> System.out.println("me gustan las patatas fritas ");
            case "alcachofas"-> System.out.println("No me gustan se ven raras ");
            case "macarrones"-> System.out.println("Los macarrones con con tomatico siempre y carne ");
            case "shushi"-> System.out.println(" el sushi de salmon solamente ");


        }
    }
}
