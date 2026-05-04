package edu.fpune.compiladores.web;

import java.util.Arrays;
import java.util.List;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

import edu.fpune.compiladores.info.InfoCompilador;

@Named
@RequestScoped
public class InfoBean {

    public List<InfoCompilador> getFases() {
        return Arrays.asList(
            new InfoCompilador("Análisis Léxico", "Convierte el código fuente en tokens."),
            new InfoCompilador("Análisis Sintáctico", "Organiza tokens en estructuras jerárquicas."),
            new InfoCompilador("Análisis Semántico", "Verifica tipos y coherencia del código."),
            new InfoCompilador("Código Intermedio", "Genera una representación optimizable."),
            new InfoCompilador("Manejo de Errores", "Detecta y reporta problemas encontrados.")
        );
    }
}
