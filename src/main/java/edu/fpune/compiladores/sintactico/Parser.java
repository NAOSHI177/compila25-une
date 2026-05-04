package edu.fpune.compiladores.sintactico;

import java.util.ArrayList;
import java.util.List;

import edu.fpune.compiladores.lexico.Token;

public class Parser {

	private List<Token> tokens;
	private int posicion;
	private Token tokenActual;
	private List<String> errores = new ArrayList<>();

	public Parser(List<Token> tokens) {
		this.tokens = tokens;
		this.posicion = 0;
		this.tokenActual = tokens.isEmpty() ? null : tokens.get(0);
	}

	// =============================
	// MÉTODO PRINCIPAL
	// =============================
	public NodoAST parse() {
		NodoAST raiz = programa();
		return raiz;
	}

	// =============================
	// GRAMÁTICA
	// =============================
	// programa → sentencia*
	private NodoAST programa() {
		NodoAST raiz = new NodoAST("PROGRAMA");

		while (tokenActual != null) {
			raiz.agregarHijo(sentencia());
		}

		return raiz;
	}

	// sentencia → asignacion
	private NodoAST sentencia() {
		return asignacion();
	}

	// asignacion → IDENTIFICADOR '=' expresion ';'
	private NodoAST asignacion() {
		NodoAST nodo = new NodoAST("ASIGNACION");

		if (tokenActual == null) {
			error("Se esperaba identificador");
			return nodo;
		}

		String id = tokenActual.getValor();
		consumirTipo("IDENTIFICADOR");

		NodoAST nodoId = new NodoAST("ID", id);

		consumir("=");

		NodoAST expr = expresion();

		consumir(";");

		nodo.agregarHijo(nodoId);
		nodo.agregarHijo(expr);

		return nodo;
	}

	// expresion → suma
	private NodoAST expresion() {
		return suma();
	}

	// suma → termino ((+ | -) termino)*
	private NodoAST suma() {
		NodoAST nodo = termino();

		while (tokenActual != null && (tokenActual.getValor().equals("+") || tokenActual.getValor().equals("-"))) {

			String op = tokenActual.getValor();
			avanzar();

			NodoAST derecho = termino();

			NodoAST nuevo = new NodoAST("OPERADOR", op);
			nuevo.agregarHijo(nodo);
			nuevo.agregarHijo(derecho);

			nodo = nuevo;
		}

		return nodo;
	}

	// termino → factor ((* | /) factor)*
	private NodoAST termino() {
		NodoAST nodo = factor();

		while (tokenActual != null && (tokenActual.getValor().equals("*") || tokenActual.getValor().equals("/"))) {

			String op = tokenActual.getValor();
			avanzar();

			NodoAST derecho = factor();

			NodoAST nuevo = new NodoAST("OPERADOR", op);
			nuevo.agregarHijo(nodo);
			nuevo.agregarHijo(derecho);

			nodo = nuevo;
		}

		return nodo;
	}

	// factor → NUMERO | IDENTIFICADOR | '(' expresion ')'
	private NodoAST factor() {

		if (tokenActual == null) {
			error("Expresión incompleta");
			return new NodoAST("ERROR");
		}

		// Número
		if (tokenActual.getTipo().equals("NUMERO")) {
			NodoAST nodo = new NodoAST("NUMERO", tokenActual.getValor());
			avanzar();
			return nodo;
		}

		// Identificador
		if (tokenActual.getTipo().equals("IDENTIFICADOR")) {
			NodoAST nodo = new NodoAST("ID", tokenActual.getValor());
			avanzar();
			return nodo;
		}

		// Paréntesis
		if (tokenActual.getValor().equals("(")) {
			avanzar();
			NodoAST nodo = expresion();
			consumir(")");
			return nodo;
		}

		error("Factor inválido: " + tokenActual.getValor());
		avanzar();
		return new NodoAST("ERROR");
	}

	// =============================
	// UTILIDADES
	// =============================

	private void avanzar() {
		posicion++;
		if (posicion < tokens.size()) {
			tokenActual = tokens.get(posicion);
		} else {
			tokenActual = null;
		}
	}

	private void consumir(String esperado) {
		if (tokenActual != null && tokenActual.getValor().equals(esperado)) {
			avanzar();
		} else {
			error("Se esperaba '" + esperado + "'");
		}
	}

	private void consumirTipo(String tipo) {
		if (tokenActual != null && tokenActual.getTipo().equals(tipo)) {
			avanzar();
		} else {
			error("Se esperaba tipo: " + tipo);
		}
	}

	// =============================
	// MANEJO DE ERRORES 
	// =============================
	private void error(String mensaje) {
		String errorMsg = "Error sintáctico: " + mensaje
				+ (tokenActual != null ? " cerca de '" + tokenActual.getValor() + "'" : "");

		errores.add(errorMsg);

		// Panic mode
		while (tokenActual != null && !tokenActual.getValor().equals(";") && !tokenActual.getValor().equals("}")) {
			avanzar();
		}

		if (tokenActual != null)
			avanzar();
	}
}