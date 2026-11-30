package U3;

public class Persona {
    private String nombre;
    private int edad;



    public void setEdad(int edadNueva) {
        if (edadNueva < 0) {
            System.out.println("La edad debe ser un número positivo");
            this.edad = 0;
        } else {
            this.edad = edadNueva;
        }
    }
    public  void setNombre(String nombreNueva) {
        this.nombre = nombreNueva;
    }
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }
}
