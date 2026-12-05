package U3;

public class CodigoEjemplo {
    static void main() {
        //Figura f1 = new Figura(3, "rojo");
        /*Figura f2 = f1;              // f2 apunta al MISMO objeto que f1
        f2.setColor("azul");
        System.out.println(f1.getColor());
        Figura f3=f1;
        f3.setColor("azul");
        System.out.println(f1.getColor());*/
        /*pintarDeVerde(f1);
        System.out.println(f1.getColor());
        //primer cambio de  figura
        cambiarFigura(f1);
        System.out.println(f1.getColor());
    */
        Figura figura = new Figura();
        
        System.out.println(figura);//
        /*Figura principal = new Figura(3, "rojo");
        Figura secundaria = null;
        if (secundaria!=null){
            System.out.println("secundaria no es null");
        }
        if (principal.getNumLados() > 2) {
            System.out.println("Principal: " + principal.getColor());
        }
        try {
            System.out.println("Secundaria: " + secundaria.getColor());
        }catch (NullPointerException e){
            System.out.println("Secundaria es null, por eso no funciona");
        }
        */

    /*
    public static void pintarDeVerde(Figura f) {
        f.setColor("verde");

        /* modifica el objeto original
        * esta la llamamos en el main nos hace el cambio del color,  y nos lo devuelve  con el get.Color que
        * tenemos en el main
        *
        *  */
    }
}

    /*public static void cambiarFigura(Figura f1) {
        f1 = new Figura(5, "negro");
        /* solo cambia la referencia local
            solo se cambia en la funcion  despues, cuando hacemos el getColor en el main
             nos devuelve que es "Verde" porque el cambio funciona dentro de la funcion pero luego desaparace
             para que se vea en el main tendria que hacer un sout dentro de la funcion solo para ver el cambio
             en la funcion

    }
*/


