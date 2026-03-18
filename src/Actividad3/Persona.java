package Actividad3;

public class Persona {
// Atributos
	String nombre;
	String apellido;
	String numeroDocumentoIdentidad;
	int edad = 0;
	boolean casado;
	
	public  Persona() {
		
	}

	

	public Persona(String nombre, String apellido, String numeroDocumentoIdentidad, int edad, boolean casado) {
	
		this.nombre = nombre;
		this.apellido = apellido;
		this.numeroDocumentoIdentidad = numeroDocumentoIdentidad;
		this.edad = edad;
		this.casado = casado;
	}



	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public String getNumeroDocumentoIdentidad() {
		return numeroDocumentoIdentidad;
	}
	public void setNumeroDocumentoIdentidad(String numeroDocumentoIdentidad) {
		this.numeroDocumentoIdentidad = numeroDocumentoIdentidad;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public boolean isCasado() {
		return casado;
	}
	public void setCasado(boolean casado) {
		this.casado = casado;
	}




	public String datos() {
		return " [nombre=" + nombre + ", apellido=" + apellido + ", numeroDocumentoIdentidad="
				+ numeroDocumentoIdentidad + ", edad=" + edad + ", casado=" + casado + "]";
	}
	
	public void mostrarDatos() {
		System.out.println(  datos());
		
	}
	
	
	
	
}
