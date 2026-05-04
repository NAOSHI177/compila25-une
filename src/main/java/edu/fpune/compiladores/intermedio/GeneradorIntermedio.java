package edu.fpune.compiladores.intermedio;

import java.util.ArrayList;
import java.util.List;
import edu.fpune.compiladores.sintactico.NodoAST;

public class GeneradorIntermedio {

	private final List<String> codigoIntermedio = new ArrayList<>();
	private int tempCount = 0;

	public List<String> generar(NodoAST nodo) {
		codigoIntermedio.clear();
		tempCount = 0;
		generarRec(nodo);
		return codigoIntermedio;
	}

	private String generarRec(NodoAST nodo) {
		if (nodo == null)
			return "";

		String tipo = nodo.getTipo();

		if (tipo.equals("Programa")) {
			for (NodoAST hijo : nodo.getHijos()) {
				generarRec(hijo);
			}
			return "";
		}

		if (tipo.equals("Asignacion")) {
			String id = extraerValor(nodo.getHijos().get(0));
			String expr = generarRec(nodo.getHijos().get(1));
			codigoIntermedio.add(id + " = " + expr);
			return id;
		}

		if (tipo.startsWith("Op:")) {
			String operador = tipo.substring(4).trim();
			String izq = generarRec(nodo.getHijos().get(0));
			String der = generarRec(nodo.getHijos().get(1));
			String temp = nuevoTemporal();
			codigoIntermedio.add(temp + " = " + izq + " " + operador + " " + der);
			return temp;
		}

		if (tipo.startsWith("Numero:") || tipo.startsWith("Identificador:")) {
			return extraerValor(nodo);
		}
//no
		if (tipo.equals("If") || tipo.equals("While") || tipo.equals("Return") || tipo.equals("Bloque")) {
			for (NodoAST hijo : nodo.getHijos()) {
				generarRec(hijo);
			}
			return "";
		}

		return "";
	}

	private String extraerValor(NodoAST nodo) {
		String tipo = nodo.getTipo();
		int i = tipo.indexOf(":");
		if (i != -1 && i + 1 < tipo.length()) {
			return tipo.substring(i + 1).trim();
		}
		return tipo;
	}

	private String nuevoTemporal() {
		return "t" + (tempCount++);
	}
}
