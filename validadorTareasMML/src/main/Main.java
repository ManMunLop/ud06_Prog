package main;

import java.time.LocalDate;
import java.util.Scanner;

import excepciones.InvalidTareaDataException;
import tarea.Tarea;

public class Main {

	public static void main (String[] args) {
		
		Scanner s = new Scanner(System.in);
		
		String nombre;
		String estado;
		int prioridad;
		LocalDate fechaInicio;
		LocalDate fechaFin;
		
		boolean nombreValido = false;
		boolean estadoValido = false;
		
		Tarea t = new Tarea();
		
		do {
			try {
				System.out.println("Introduce el nombre de la tarea");
				nombre = s.nextLine();
			
				t.setNombre(nombre);
				nombreValido = true;
				s.reset();
			} catch (InvalidTareaDataException td) {
				System.out.println(td.getMessage());
			}
		}
		while (!nombreValido);
	}
}
