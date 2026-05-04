package edu.fpune.compiladores.web;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import edu.fpune.compiladores.lexico.Lexer;
import edu.fpune.compiladores.lexico.Token;
import edu.fpune.compiladores.sintactico.NodoAST;
import edu.fpune.compiladores.sintactico.Parser;
import edu.fpune.compiladores.semantico.TablaSimbolos;

@Named("semanticoBean")
@ViewScoped
public class SemanticoBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private String codigoFuente;
	private NodoAST ast;
	private TablaSimbolos tablaSimbolos;
	private List<String> errores;
	private boolean exitoso;

	// =====================
	// Métodos principales
	// =====================
	public void analizarSemantica() {
		try {
			Lexer lexer = new Lexer();
			List<Token> tokens = lexer.analizar(codigoFuente);

			Parser parser = new Parser(tokens);
			ast = parser.parse();

			tablaSimbolos = new TablaSimbolos();
			errores = new ArrayList<>();
			exitoso = true;

			analizarNodo(ast);

			if (!errores.isEmpty()) {
				exitoso = false;
			}

		} catch (Exception e) {
			errores = new ArrayList<>();
			errores.add("Error: " + e.getMessage());
			e.printStackTrace();
			exitoso = false;
		}
	}

	/** Analiza cada nodo del AST para semántica */
	private void analizarNodo(NodoAST nodo) {
		if (nodo == null)
			return;
		List<NodoAST> hijos = nodo.getHijos();
		if (hijos == null)
			hijos = new ArrayList<>();
		String tipoNodo = nodo.getTipo() != null ? nodo.getTipo() : "";

		switch (tipoNodo) {
		case "Asignacion":
			verificarAsignacion(nodo);
			break;

		case "If":
		case "While":
			if (hijos.size() > 1) {
				String tipoCond = analizarExpresionConTipos(hijos.get(1));
				if (!"boolean".equals(tipoCond)) {
					errores.add("La condición en " + tipoNodo + " debe ser boolean, se encontró: " + tipoCond);
				}
			}
			for (int i = 2; i < hijos.size(); i++) {
				analizarNodo(hijos.get(i));
			}
			break;

		case "Return":
			if (!hijos.isEmpty()) {
				analizarExpresionConTipos(hijos.get(0));
			}
			break;

		default:
			for (NodoAST hijo : hijos) {
				analizarNodo(hijo);
			}
			break;
		}
	}

	/** Verifica asignaciones de variables */
	private void verificarAsignacion(NodoAST nodo) {
		List<NodoAST> hijos = nodo.getHijos();
		if (hijos == null || hijos.size() < 2)
			return;

		NodoAST idNodo = hijos.get(0);
		NodoAST valorNodo = hijos.get(1);

		String tipoValor = analizarExpresionConTipos(valorNodo);

		if (tablaSimbolos == null)
			tablaSimbolos = new TablaSimbolos();

		if (!tablaSimbolos.estaDeclarado(idNodo.getValor())) {
			tablaSimbolos.declarar(idNodo.getValor(), tipoValor);
		} else {
			String tipoDeclarado = tablaSimbolos.obtenerTipo(idNodo.getValor());
			if (!tipoDeclarado.equals(tipoValor)) {
				errores.add("Error de tipos: variable '" + idNodo.getValor() + "' es de tipo " + tipoDeclarado
						+ " y se intenta asignar " + tipoValor);
			}
		}
	}

	/** Analiza expresiones y retorna su tipo */
	private String analizarExpresionConTipos(NodoAST nodo) {
		if (nodo == null)
			return "desconocido";

		if (errores == null)
			errores = new ArrayList<>();
		List<NodoAST> hijos = nodo.getHijos();
		if (hijos == null)
			hijos = new ArrayList<>();

		String tipoNodo = nodo.getTipo() != null ? nodo.getTipo() : "";

		// Operadores
		if (tipoNodo.startsWith("Op:")) {
			if (hijos.size() != 2)
				return "desconocido";

			String tipoIzq = analizarExpresionConTipos(hijos.get(0));
			String tipoDer = analizarExpresionConTipos(hijos.get(1));

			if (!tipoIzq.equals(tipoDer)) {
				errores.add("Incompatibilidad de tipos en " + tipoNodo + ": " + tipoIzq + " vs " + tipoDer);
				return "desconocido";
			}

			if (tipoNodo.matches("Op: >|Op: <|Op: ==|Op: !=")) {
				return "boolean";
			}

			return tipoIzq;
		}

		// Identificador
		if (tipoNodo.startsWith("Identificador")) {
			String nombre = nodo.getValor() != null ? nodo.getValor().replace("Identificador: ", "") : "";

			if (tablaSimbolos == null)
				tablaSimbolos = new TablaSimbolos();

			if (!tablaSimbolos.estaDeclarado(nombre)) {
				errores.add("Variable no declarada: " + nombre);
				return "desconocido";
			}
			String tipoVar = tablaSimbolos.obtenerTipo(nombre);
			return tipoVar != null ? tipoVar : "desconocido";
		}

		// Literal numérico
		if (tipoNodo.startsWith("Numero")) {
			return "int";
		}

		// Otros nodos
		String tipo = "desconocido";
		for (NodoAST hijo : hijos) {
			String tipoHijo = analizarExpresionConTipos(hijo);
			if (!"desconocido".equals(tipoHijo)) {
				tipo = tipoHijo;
			}
		}

		return tipo;
	}

	// =====================
	// Ejemplos
	// =====================
	public void ejemplo1() {
		this.codigoFuente = "x = 5; y = 10;";
		analizarSemantica();
	}

	public void ejemplo2() {
		this.codigoFuente = "if (x > 0) { y = 1; } else { y = 2; }";
		analizarSemantica();
	}

	/** Código de prueba exitoso */
	public void codigoExitoso() {
		this.codigoFuente = "contador = 0;\n" + "while (contador < 5) {\n" + "    contador = contador + 1;\n" + "}";

		this.errores = null;
		this.exitoso = true;
		this.tablaSimbolos = new TablaSimbolos();
		this.tablaSimbolos.declarar("contador", "int");
	}

	// =====================
	// Getters y setters
	// =====================
	public String getCodigoFuente() {
		return codigoFuente;
	}

	public void setCodigoFuente(String codigoFuente) {
		this.codigoFuente = codigoFuente;
	}

	public NodoAST getAst() {
		return ast;
	}

	public TablaSimbolos getTablaSimbolos() {
		return tablaSimbolos;
	}

	public List<String> getErrores() {
		return errores;
	}

	public boolean isExitoso() {
		return exitoso;
	}
}
