package edu.fpune.compiladores.web;

import java.util.List;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.FacesContext;
import jakarta.faces.context.Flash;
import jakarta.inject.Named;

import edu.fpune.compiladores.lexico.Lexer;
import edu.fpune.compiladores.lexico.Token;

@Named
@RequestScoped
public class LexerBean {
	private String codigoFuente;
	private List<Token> tokens;
    private String resultado;


	public LexerBean() {
		codigoFuente = "";
		setResultado("");
	}

	public void analizar() {
		Lexer lexer = new Lexer();
		tokens = lexer.analizar(codigoFuente);
        resultado = "Análisis léxico exitoso. Tokens generados: " + tokens.size();

	}

	public String getCodigoFuente() {
		return codigoFuente;
	}

	public void setCodigoFuente(String codigoFuente) {
		this.codigoFuente = codigoFuente;
	}

	public List<Token> getTokens() {
		return tokens;
	}

	public String getResultado() {
		return resultado;
	}

	public void setResultado(String resultado) {
		this.resultado = resultado;
	}
	public String irAParser() {
	    FacesContext context = FacesContext.getCurrentInstance();
	    Flash flash = context.getExternalContext().getFlash();
	    flash.put("codigoFuente", this.codigoFuente);
	    return "parser?faces-redirect=true"; // redirecciona a parser.xhtml
	}
}
