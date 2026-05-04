package edu.fpune.compiladores.web;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import edu.fpune.compiladores.intermedio.GeneradorIntermedio;
import edu.fpune.compiladores.lexico.Lexer;
import edu.fpune.compiladores.lexico.Token;
import edu.fpune.compiladores.sintactico.NodoAST;
import edu.fpune.compiladores.sintactico.Parser;

@Named("intermedioBean")
@SessionScoped
public class IntermedioBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private String codigoFuente = "";
	private String resultado = "";
	private List<Instruccion> instrucciones = new ArrayList<>();

	public void generar() {
		try {
			Lexer lexer = new Lexer();
			List<Token> tokens = lexer.analizar(codigoFuente);

			Parser parser = new Parser(tokens);
			NodoAST raiz = parser.parse();

			GeneradorIntermedio generador = new GeneradorIntermedio();
			List<String> codigo = generador.generar(raiz);

			instrucciones.clear();
			int paso = 1;
			for (String linea : codigo) {
				instrucciones.add(new Instruccion(paso++, linea));
			}

			resultado = "✅ Generación de código intermedio completada exitosamente.";
		} catch (Exception e) {
			resultado = "❌ Error: " + e.getMessage();
			instrucciones.clear();
		}
	}

	public void cargarEjemplo() {
		codigoFuente = "x = 5 + 3;\n" + "y = x + 2;\n" + "z = y + 7;";
		resultado = "";
		instrucciones.clear();
	}

	public String getCodigoFuente() {
		return codigoFuente;
	}

	public void setCodigoFuente(String codigoFuente) {
		this.codigoFuente = codigoFuente;
	}

	public String getResultado() {
		return resultado;
	}

	public List<Instruccion> getInstrucciones() {
		return instrucciones;
	}
}
