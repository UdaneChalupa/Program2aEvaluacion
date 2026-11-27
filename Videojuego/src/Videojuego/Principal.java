
package Videojuego;

public class Principal {

    public static void main(String[] args) {

        //campesino
        Campesino campesino = new Campesino("Juan", 1, 100, "azada", 0);
        //crear campesino
        campesino.presentarse();
        campesino.play();
        campesino.venderCosecha();
        
        //mago
        Mago mago = new Mago("Merlin", 5, 80, 12, Tipo.FUEGO);
        //crear mago
        mago.presentarse();
        mago.play();
        mago.meditar(5);
        
        //soldado
        Soldado soldado = new Soldado("Pedro", 3, 100, "Lanza", 5);
        //crear soldado
        soldado.presentarse();
        soldado.play();
        soldado.recibirDanio(10);

     

       

     

        

        

    }
}
