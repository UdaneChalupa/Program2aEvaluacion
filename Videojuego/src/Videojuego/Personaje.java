package Videojuego;
import java.util.Scanner;
public class Personaje {

	
		
		Scanner teclado=new Scanner(System.in);
		
			protected Personaje Personaje;
			protected String nombre;
			protected int nivel;
			protected int puntosVida;
		
		
		public Personaje(String nombre, int nivel, int puntosVida) {
			this.nombre=nombre;
			this.nivel=nivel;
			this.puntosVida=puntosVida;
		}
		public void presentarse() {
			System.out.println("Se llama "+ nombre +" es de nivel "+ nivel+ " y tiene "+ puntosVida + "vidas");
		}

		public void play() {
			
		}
		
		public void recibirDanio(int cantidad) {
			puntosVida=puntosVida-cantidad;
		}
}

