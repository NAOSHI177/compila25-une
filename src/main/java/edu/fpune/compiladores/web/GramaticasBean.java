package edu.fpune.compiladores.web;

import java.io.Serializable;
import java.util.List;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import edu.fpune.compiladores.gramaticas.AnalizadorGramaticas;

@Named("gramaticasBean") // nombre igual al del xhtml
@ViewScoped
public class GramaticasBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private String gramatica;
    private String tipo;
    private List<String> derivaciones;

    public void analizar() {
        AnalizadorGramaticas ag = new AnalizadorGramaticas();
        tipo = ag.detectarTipo(gramatica);
        derivaciones = ag.generarDerivaciones("S", gramatica);
    }


    public String getGramatica() { return gramatica; }
    public void setGramatica(String gramatica) { this.gramatica = gramatica; }
    public String getTipo() { return tipo; }
    public List<String> getDerivaciones() { return derivaciones; }
}
