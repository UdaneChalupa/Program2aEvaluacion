package Videojuego;

public class Soldado extends Personaje {
	
	private String arma;
	private int armadura;
	

	public Soldado(String nombre, int nivel, int puntosVida, String arma, int armadura) {
		super(nombre,nivel,puntosVida);
		this.arma=arma;
		this.armadura=armadura;
	}
	//override
	public void play() {
		if (arma.equalsIgnoreCase("Lanza")) {
			System.out.println("has hecho daño con la Lanza 5 de daño");
		}else if (this.arma.equalsIgnoreCase("Espada larga")){
			System.out.println("has hecho daño con la espada larga 6 de daño");
		}
	}
	public void hacerDanio(int cantidad) {
		super.puntosVida=super.puntosVida-cantidad+armadura;
	}
	
}
