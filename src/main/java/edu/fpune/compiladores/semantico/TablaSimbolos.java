package edu.fpune.compiladores.semantico;

import java.util.HashMap;
import java.util.Map;

import edu.fpune.compiladores.sintactico.VariableTipo;

public class TablaSimbolos {
	private Map<String, String> tabla = new HashMap<>();

	public void declarar(String nombre, String tipo) {
		tabla.put(nombre, tipo);
	}

	public boolean estaDeclarado(String nombre) {
		return tabla.containsKey(nombre);
	}

	public String obtenerTipo(String nombre) {
		return tabla.get(nombre);
	}

	public Map<String, String> getTabla() {
		return tabla;
	}

	public java.util.List<VariableTipo> getListaVariables() {
		java.util.List<VariableTipo> lista = new java.util.ArrayList<>();
		for (java.util.Map.Entry<String, String> entry : tabla.entrySet()) {
			lista.add(new VariableTipo(entry.getKey(), entry.getValue()));
		}
		return lista;
	}

}
