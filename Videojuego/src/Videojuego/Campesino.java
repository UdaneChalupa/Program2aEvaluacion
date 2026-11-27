package Videojuego;

public class Campesino  extends Personaje{

	private String herramienta;
	private int cosechaRecolectada;
	
	//override
	public void play() {
		
		if (herramienta.equalsIgnoreCase("azada")) {
			cosechaRecolectada=cosechaRecolectada+5;
		}
	else {
		cosechaRecolectada=cosechaRecolectada+3;
		
	}
		System.out.println("valor de cosecha recolectada"+ cosechaRecolectada);
	}
	public void venderCosecha() {
		System.out.println(100*cosechaRecolectada);
		cosechaRecolectada=0;
	}
	public Campesino(String nombre, int nivel, int puntosVida, String herramientas, int osechaRecolectada) {
		super(nombre,nivel,puntosVida);
		this.herramienta=herramienta;
		this.cosechaRecolectada=cosechaRecolectada;
	}
}
