package visitas;

import zoo.Animal;

public class Visitas {
    public static void main(String[] args) {
        Animal leo = new Animal("Leo", 7);   // línea 1
        leo.nombre = "Leoncio";              // accedo directamente al atributo  porque esta en publico
      //  leo.edad = 8;                        // no se puede acceder porque es privado
       // leo.peso = 190.5;                    // no deja acceder porque esta fuera del paquete zoo, aunque lo importe
        //leo.dormir();                        // no deja acceder a la funcion dormir porque es privada
        System.out.println(leo.nombre);      // si te deja porque estas haciendo un sout de un atributo publico
    }
}