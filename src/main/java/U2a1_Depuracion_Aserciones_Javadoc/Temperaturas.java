package U2a1_Depuracion_Aserciones_Javadoc;

import java.util.Scanner;
/**
 * Registro de las temperaturas máximas de una semana.
 */
public class Temperaturas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int suma = 0;
        int maxima = -30;
        /*la maxima al ser -30 , cualquier valor que modifique la maxima se va a convertir en maxima, y esto nos
        * permite tener la maxima en temperaturas bajo cero la mas cercana a 0 */
        int diaMaxima = 0;
        int heladas = 0;
        for (int dia = 1; dia <= 7; dia++) {
            int temp = leerEntero(sc, "Temperatura del " + nombreDia(dia) + ": ", -30, 50);
            suma += temp;
            if (temp > maxima){
                maxima = temp;
                diaMaxima = dia;
            }
                /*al no estar diaMaxima dentro del if no me almacena el dia que es la temperatura maxima*/
            if (esHelada(temp)) {
                heladas++;
            }
        }
        double media = calcularMedia(suma, 7);
        System.out.printf("Media de la semana: %.1f ºC%n", media);
        System.out.println("Máxima: " + maxima + " ºC (" + nombreDia(diaMaxima) + ")");
        System.out.println("Días de helada: " + heladas);
    }
    public static String nombreDia(int dia) {
        String nombre;
        switch (dia) {
            case 1:
                nombre = "lunes";
                break;
            case 2:
                nombre = "martes";
                break;
            case 3:
                nombre = "miércoles";
                break;
                /**
                 * al no haber un break antes, cuando entrabamos al swtich retornaba jueves
                 * */
            case 4:
                nombre = "jueves";
                break;
            case 5:
                nombre = "viernes";
                break;
            case 6:
                nombre = "sábado";
                break;
            case 7:
                nombre = "domingo";
                break;
            default:
                nombre = "desconocido";
                break;
        }
        return nombre;
    }
    public static boolean esHelada(int temp) {
        return temp <= 0;
        /*que 0 grados se considera helada */
    }
    public static double calcularMedia(int suma, int dias) {
        /*falta castear la suma como un double, asi evitamos la perdida de informacion*/
        double media = (double)(suma) / dias;
        return media;
    }
    public static int leerEntero(Scanner sc, String mensaje, int min, int max) {
        int valor = min - 1;
        do {
            System.out.print(mensaje);
            try {
                valor = Integer.parseInt(sc.nextLine().trim());
                if (valor < min || valor > max) {
                    System.out.println("Debe estar entre " + min + " y " + max);
                }
            } catch (NumberFormatException e) {
                System.out.println("No es un número entero");
                valor = min - 1;
            }
        } while (valor < min || valor > max);
        return valor;
    }
}
