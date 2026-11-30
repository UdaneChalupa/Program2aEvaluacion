
package Videojuego;

public class Soldado extends Personaje {

    private String arma;
    private int armadura;

    public Soldado(String nombre, int nivel, int puntosVida,
                   String arma, int armadura) {

        super(nombre, nivel, puntosVida);

        this.arma = arma;
        this.armadura = armadura;
    }

    @Override
    public void play() {
        if (arma.equalsIgnoreCase("Lanza")) {
            System.out.println("Has hecho daño con la Lanza: 5 de daño");
        } else if (arma.equalsIgnoreCase("Espada larga")) {
            System.out.println("Has hecho daño con la espada larga: 6 de daño");
        }
    }

    @Override
    public void recibirDanio(int cantidad) {
        int danioReal = Math.max(0, cantidad - armadura);

        super.recibirDanio(danioReal);

        System.out.println("Daño recibido: " + danioReal);
        System.out.println("Vida restante: " + puntosVida);
    }
}
