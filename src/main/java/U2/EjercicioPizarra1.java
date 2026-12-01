package U2;


import java.util.Scanner;
public class EjercicioPizarra1 {
    static void main() {
        int precio=20;
        String respuesta=" ";
        Scanner sc = new Scanner(System.in);


        System.out.print("¿Quieres ir al cine? (s/n) -> ");
        respuesta = sc.nextLine();//declaro la entrada del escanner  en la variable respuesta
        respuesta = respuesta.toLowerCase();//lo paso a minusculas por si acaso
        if (respuesta.equals("s")) {//si la respuesta es s entro a esta parte y pregunto la hora y si tengo dinero
            System.out.println("Tienes dinero que las entradas valen "+precio+" €");
            int dinero=sc.nextInt();
            System.out.println("¿A qué hora quieres ir?");
            if ((precio*2)<=dinero) {//si ha dicho que si calculo el precio si tengo mas dinero que lo que vale le digo que invito
                System.out.println("dinero hay para invitar");
            }else{
                System.out.println("no me da para los dos");//no me da para invitar
            }

        } else {//si le digo que no carita triste, y le digo que me voy solo
            System.out.println("\u2639");

            System.out.println("Pues me voy solo que vale "+precio);
        }
    }

}
