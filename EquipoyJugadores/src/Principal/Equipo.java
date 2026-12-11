package Principal;

import java.util.ArrayList;

public class Equipo {

	private String NombreEquipo;
	private String NombreJuego;
	private ArrayList<Jugador> jugadores;
	
	public String getNombreEquipo() {
		return NombreEquipo;
	}
	public void setNombreEquipo(String nombreEquipo) {
		NombreEquipo = nombreEquipo;
	}
	public String getNombreJuego() {
		return NombreJuego;
	}
	public void setNombreJuego(String nombreJuego) {
		NombreJuego = nombreJuego;
	}
	public ArrayList<Jugador> getJugadores() {
		return jugadores;
	}
	public void setJugadores(ArrayList<Jugador> jugadores) {
		this.jugadores = jugadores;
	}
	//añadir jugadores
	public void agregarJugador(Jugador jugador) {
		jugadores.add(jugador);
	}

	public Equipo(String nombreEquipo, String nombreJuego, ArrayList<Jugador> jugadores) {
		super();
		NombreEquipo = nombreEquipo;
		NombreJuego = nombreJuego;
		this.jugadores = jugadores;

	}
	@Override
	public String toString() {
		return "Equipo [NombreEquipo=" + NombreEquipo + ", NombreJuego=" + NombreJuego + ", jugadores=" + jugadores+ "]";
	}



}
