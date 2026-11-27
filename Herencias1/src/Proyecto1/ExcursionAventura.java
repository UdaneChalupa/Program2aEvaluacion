package Proyecto1;

public class ExcursionAventura extends Excursion {

    private Dificultad dificultad;

    public ExcursionAventura(String codigo, Destino destino,
            int numeroParticipantes, double distanciaRecorrida,
            double duracion, Dificultad dificultad) {

        super(codigo, destino, numeroParticipantes,
                distanciaRecorrida, duracion);

        this.dificultad = dificultad;
    }

    @Override
    public String toString() {

        return super.toString()
                + "\nExcursionAventura [dificultad=" + dificultad + "]";
    }

    @Override
    public double calcularPrecio() {

        double total = super.calcularPrecio();

        if (dificultad == Dificultad.MEDIO) {
            total = total + 150;
        }

        if (dificultad == Dificultad.EXTREMO) {
            total = total + 300;
        }

        return total;
    }
}