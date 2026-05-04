package edu.fpune.compiladores.web;

import java.io.Serializable;

/**
 * Representa una instrucción de código intermedio (TAC).
 */
public class Instruccion implements Serializable {
    private static final long serialVersionUID = 1L;

    private int paso;
    private String codigo;

    public Instruccion(int paso, String codigo) {
        this.paso = paso;
        this.codigo = codigo;
    }

    public int getPaso() { return paso; }
    public String getCodigo() { return codigo; }

    public void setPaso(int paso) { this.paso = paso; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
}
