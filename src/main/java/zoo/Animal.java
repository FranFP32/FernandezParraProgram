package zoo;

public class Animal {
    public String nombre;
    private int edad;
    double peso;

    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    private void dormir() {
        System.out.println(nombre + " duerme");
    }
}