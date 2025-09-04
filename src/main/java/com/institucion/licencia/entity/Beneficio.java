package com.institucion.licencia.entity;

import java.time.LocalDate;

public abstract class Beneficio {

	private Long id;
	
	private Usuario usuario;
	
	private LocalDate fechaInicio;
	private LocalDate fechaFin;
	private boolean estado;
	
}
