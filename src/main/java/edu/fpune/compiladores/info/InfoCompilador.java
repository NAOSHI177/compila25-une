package edu.fpune.compiladores.info;

public class InfoCompilador {
	private String fase;
	private String descripcion;

	public InfoCompilador(String fase, String descripcion) {
		this.fase = fase;
		this.descripcion = descripcion;
	}

	public String getFase() {
		return fase;
	}

	public String getDescripcion() {
		return descripcion;
	}
}
