public class Circulo extends Figura {

    public Circulo(String color) {
        super(color);
    }

    @Override
    public void dibujar() {
        System.out.println("Dibujando un círculo de color " + color + ".");
    }
}