
package Videojuego;

public class Campesino extends Personaje {

    private String herramienta;
    private int cosechaRecolectada;

    @Override
    public void play() {
        if (herramienta.equalsIgnoreCase("azada")) {
            cosechaRecolectada = cosechaRecolectada + 5;
        } else {
            cosechaRecolectada = cosechaRecolectada + 3;
        }

        System.out.println("Valor de cosecha recolectada: " + cosechaRecolectada);
    }

    public void venderCosecha() {
        System.out.println("Dinero obtenido: " + (100 * cosechaRecolectada));
        cosechaRecolectada = 0;
    }

    public Campesino(String nombre, int nivel, int puntosVida,
                     String herramienta, int cosechaRecolectada) {

        super(nombre, nivel, puntosVida);

        this.herramienta = herramienta;
        this.cosechaRecolectada = cosechaRecolectada;
    }
}
