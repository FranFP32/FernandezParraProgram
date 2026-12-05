package U3;

public class Figura {
    public int numLados;
    public String color;

    public Figura() {
        this(0,"blanco");
       /*constructor vacio
       * me devuelve esto cuando no el paso ningun valor*/
    }
    public Figura(int numLados){
        this(numLados,"blanco");
        //System.out.println("Constructor 1");

        /*
        *llama al constructor 3 porque tengo el numero de lados
        *  para llamar constructor 2 tendria que pasarle  desde este
        * con el String del color
        * */
    }
    public Figura(String color) {
        this(0,color);
        //System.out.println("Constructor 2");
    }

    public Figura(int numLados, String color) {
        this.numLados = numLados;
        this.color = color;
        //constructor del objet
       // System.out.println("Constructor 3");
    }

        /*SI NO PONEMOS GETTER AND SETTER NO PODEMOS TOCAR LOS ATRIBUTOS FUERA DE LA CLASE
         */

    /*Con esto retornamos el valor al main */
    public int getNumLados() {
        return numLados;
    }

    /*Con esto  almaceno los datos que le paso a los atributos */
    public void setNumLados(int numLados) {

        if (numLados<=0){
            System.out.println("El numero de lados no puede ser  0 o menos");
            this.numLados = 0;
        }else {
            this.numLados = numLados;
        }

    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        String forma;
        switch (numLados){
            case 3:
                 forma="Triangulo Rojo";
                break;
            case 4:
                forma="Cuadrilatero Verde";
                break;
            default:
                forma="Figura de 7 lados Azul";
                break;

        }
        String valorRetorno= forma;
        return valorRetorno;
    }
}
