package Clases;

public class Tabajador extends Persona{
	private String usuario;
	private String contraseña;
	private Cargo cargo;
	
	public Tabajador(String dNI, String nombre, String usuario, String contraseña, Cargo cargo) {
		super(dNI, nombre);
		this.usuario = usuario;
		this.contraseña = contraseña;
		this.cargo = cargo;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getContraseña() {
		return contraseña;
	}

	public void setContraseña(String contraseña) {
		this.contraseña = contraseña;
	}

	public Cargo getCargo() {
		return cargo;
	}

	public void setCargo(Cargo cargo) {
		this.cargo = cargo;
	}

	@Override
	public void visualizar() {
		System.out.println(this.getDNI() + "  " + this.getNombre() + " | Usuario: " + usuario + " | Cargo: " + cargo);
	}
}
