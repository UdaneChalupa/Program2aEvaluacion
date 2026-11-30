
package Videojuego;

public class Mago extends Personaje {

    private int hechizos;
    private Tipo ataque;

    public Mago(String nombre, int nivel, int puntosVida,
                int hechizo, Tipo ataque) {

        super(nombre, nivel, puntosVida);

        this.hechizos = hechizo;
        this.ataque = ataque;
    }

    public void meditar(int cantidad) {
        hechizos = hechizos + cantidad;
    }

    @Override
    public void play() {
        if (hechizos >= 10) {
            hechizos = hechizos - 1;

            System.out.println("El ataque es de tipo " + ataque);
        } else {
            System.out.println("Te has quedado sin hechizos, tienes que meditar");
        }
    }

    @Override
    public void presentarse() {
        super.presentarse();

        System.out.println("Es un mago con " + hechizos
                + " hechizos y es de ataque tipo " + ataque);
    }
}
