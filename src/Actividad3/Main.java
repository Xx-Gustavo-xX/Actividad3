package Actividad3;



public class Main {

	public static void main(String[] args) {
		
		Persona persona1 = new Persona("Piter", "Huaquipa", "001", 21, false);
		
		System.out.println("Persona1: \n" + persona1.getNombre());
		System.out.println( persona1.getApellido());
		System.out.println( persona1.getNumeroDocumentoIdentidad());
		System.out.println( persona1.getEdad());
		System.out.println( persona1.isCasado() + "\n");
		
		
		Persona persona2 = new Persona("Gustavo", "Lafuente", "4929321", 12, true);
		
		System.out.println("Persona2: \n" + persona2.getNombre());
		System.out.println( persona2.getApellido());
		System.out.println( persona2.getNumeroDocumentoIdentidad());
		System.out.println( persona2.getEdad());
		System.out.println( persona2.isCasado() + "\n");
		
	
		Persona persona3 = new Persona(); 
		persona3.setNombre("Sumi");
		persona3.setApellido("Castro");
		persona3.setNumeroDocumentoIdentidad("11992321123");
		persona3.setEdad(19);
		persona3.setCasado(false);
		 
		System.out.println("Datos persona 3: " );
		persona3.mostrarDatos();
		
		persona3.setNombre("Rinda");
		persona3.setApellido("Gonzales");
		persona3.setEdad(22);
		persona3.setNumeroDocumentoIdentidad("1184792");
		persona3.setCasado(true);
		
		System.err.println("Datos actualizados persona 3: ");
		persona3.mostrarDatos();
	}

}