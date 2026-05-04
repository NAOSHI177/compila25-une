package edu.fpune.compiladores.semantico;

import java.util.ArrayList;
import java.util.List;

import edu.fpune.compiladores.lexico.Token; 

public class VerificadorTipos {

	private List<Token> tokens;
	private TablaSimbolos tabla;
	private List<String> errores = new ArrayList<>();

	public VerificadorTipos(List<Token> tokens) {
		this.tokens = tokens;
		this.tabla = new TablaSimbolos();
	}

	public boolean verificar() {
		for (int i = 0; i < tokens.size() - 3; i++) {
			Token id = tokens.get(i);
			Token igual = tokens.get(i + 1);
			Token valor = tokens.get(i + 2);
			Token fin = tokens.get(i + 3);

			if (id.getTipo().equals("IDENTIFICADOR") && igual.getValor().equals("=")) {
				String tipoValor = deducirTipo(valor);

				// Declaración implícita
				if (!tabla.estaDeclarado(id.getValor())) {
					tabla.declarar(id.getValor(), tipoValor);
				} else {
					String tipoDeclarado = tabla.obtenerTipo(id.getValor());
					if (!tipoCompatible(tipoDeclarado, tipoValor)) {
						errores.add("Error: Incompatibilidad de tipos. Variable '" + id.getValor() + "' es de tipo "
								+ tipoDeclarado + " y no puede asignarse un valor de tipo " + tipoValor);
					}
				}
			}
		}

		return errores.isEmpty(); // <- Solo devuelve true si no hay errores
	}

	// Detecta el tipo de un token literal
	private String deducirTipo(Token token) {
		if (token.getTipo().equals("NUMERO")) {
			return token.getValor().contains(".") ? "float" : "int";
		}
		if (token.getTipo().equals("CADENA")) {
			return "string";
		}
		return "desconocido"; // o puede lanzar error
	}

	// Define compatibilidad simple entre tipos
	private boolean tipoCompatible(String tipo1, String tipo2) {
		return tipo1.equals(tipo2);
	}

	public List<Token> getTokens() {
		return tokens;
	}

	public void setTokens(List<Token> tokens) {
		this.tokens = tokens;
	}

	public TablaSimbolos getTabla() {
		return tabla;
	}

	public void setTabla(TablaSimbolos tabla) {
		this.tabla = tabla;
	}

	public void setErrores(List<String> errores) {
		this.errores = errores;
	}

	public List<String> getErrores() {
		return errores;
	}

	public TablaSimbolos getTablaSimbolos() {
		return tabla;
	}
}
