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
		
	
		Persona persona3 = new Persona("Miguel", "Coca", "312342", 19, false);
		
		System.out.println("Persona3: \n" + persona3.getNombre());
		System.out.println( persona3.getApellido());
		System.out.println( persona3.getNumeroDocumentoIdentidad());
		System.out.println( persona3.getEdad());
		System.out.println( persona3.isCasado() + "\n");
		
	}

}
