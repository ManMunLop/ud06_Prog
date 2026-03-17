package tarea;

import java.time.LocalDate;

import excepciones.InvalidTareaDataException;
import excepciones.TareaStateException;

public class Tarea {

	private String nombre; 
	private Estado estado; 
	private int Prioridad; 
	private LocalDate FechaDeInicio; 
	private LocalDate FechaDeFin;

	public Tarea() {

	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		
		 if (nombre == null) {
	            throw new InvalidTareaDataException("El nombre no puede estar vacio");
	        }
		 if (nombre.isBlank()) {
	            throw new InvalidTareaDataException("El nombre no puede estar en blanco");
	        }
		 if (nombre.length() < 3) {
	            throw new InvalidTareaDataException("El nombre no puede tener menos de 3 caracteres");
	        }
		
		this.nombre = nombre;
	}

	public Estado getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		
		if (!estado.equals(Estado.COMPLETADA)||!estado.equals(Estado.EN_PROGRESO)||
				!estado.equals(Estado.PENDIENTE)) {
				throw new TareaStateException("El estado solo puede ser completada, "
						+ "en_progreso o pendiente");
		}
		
		Estado.valueOf(estado);
	}

	public int getPrioridad() {
		return Prioridad;
	}

	public void setPrioridad(int prioridad) {
		Prioridad = prioridad;
	}

	public LocalDate getFechaDeInicio() {
		return FechaDeInicio;
	}

	public void setFechaDeInicio(LocalDate fechaDeInicio) {
		FechaDeInicio = fechaDeInicio;
	}

	public LocalDate getFechaDeFin() {
		return FechaDeFin;
	}

	public void setFechaDeFin(LocalDate fechaDeFin) {
		FechaDeFin = fechaDeFin;
	}
	
	
	
}
