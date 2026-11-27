package Proyecto1;

public class Principal {

    public static void main(String[] args) {

        ExcursionCultural excursionCulturalEstudiantes =
                new ExcursionCultural("1", Destino.CIUDAD,
                        25, 150, 10, true);

        System.out.println(excursionCulturalEstudiantes);
        System.out.println("Precio: "
                + excursionCulturalEstudiantes.calcularPrecio() + " euros");


        ExcursionBuceo excursionBuceoConEquipo =
                new ExcursionBuceo("2", Destino.PLAYA,
                        10, 100, 1, false, 6, true);

        System.out.println(excursionBuceoConEquipo);
        System.out.println("Precio: "
                + excursionBuceoConEquipo.calcularPrecio() + " euros");


        ExcursionAventura excursionAventura =
                new ExcursionAventura("3", Destino.MONTANA,
                        10, 50, 3, Dificultad.EXTREMO);

        System.out.println(excursionAventura);
        System.out.println("Precio: "
                + excursionAventura.calcularPrecio() + " euros");

    }
}