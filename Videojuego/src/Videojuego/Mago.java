package Videojuego;

public class Mago extends Personaje {
	private int hechizos;
	private  Tipo ataque;
	
	public Mago(String nombre, int nivel, int puntosVida, int hechizo, Tipo ataque) {
		super(nombre,nivel,puntosVida);
		this.hechizos=hechizos;
		this.ataque=ataque;
		}
	public void meditar(int cantidad) {
		hechizos=hechizos+cantidad;
	}
	//override
	public void play() {
		if(hechizos>=10) {
			hechizos=hechizos-1;
			System.out.println("el ataque es de tipo"+ hechizos);
		}
		else {
			System.out.println("te has quedado sin hechizos tienes que meditar");
		}

	}
	//override
	public void presentarse() {
		super.presentarse();
		System.out.println("es un mago con"+ hechizos+"hechizos y es de ataque tipo"+ ataque);
	}
}
