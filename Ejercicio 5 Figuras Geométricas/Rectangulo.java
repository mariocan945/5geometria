public class Rectangulo extends Figura {

    public Rectangulo(String color) {
        super(color);
    }

    @Override
    public void dibujar() {
        System.out.println("Dibujando un rectángulo de color " + color + ".");
    }
}