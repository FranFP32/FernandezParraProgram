package U3;

public class Figura {
    public int numLados;
    public String color;

    public int getNumLados() {
        return numLados;
    }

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
}
