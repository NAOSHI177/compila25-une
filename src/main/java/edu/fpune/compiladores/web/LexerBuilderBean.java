package edu.fpune.compiladores.web;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import edu.fpune.compiladores.lexico.*;

@Named("lexerBuilderBean")
@ViewScoped
public class LexerBuilderBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private String codigoFuente;
	private List<TokenB> tokens;

	public LexerBuilderBean() {
	}

	public void analizar() {
		LexerConBuilder lexer = new LexerConBuilder();
		tokens = lexer.analizar(codigoFuente);
	}

	public void cargarEjemplo1() {
		codigoFuente = "if (x > 0) {\n    return x;\n}";
		analizar();
	}

	public void cargarEjemplo2() {
		codigoFuente = "while (i < 10) i = i + 1;";
		analizar();
	}

	// Getters y setters
	public String getCodigoFuente() {
		return codigoFuente;
	}

	public void setCodigoFuente(String codigoFuente) {
		this.codigoFuente = codigoFuente;
	}

	public List<TokenB> getTokens() {
		return tokens;
	}

	public void setTokens(List<TokenB> tokens) {
		this.tokens = tokens;
	}
}
