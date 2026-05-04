package edu.fpune.compiladores.lexico;

public class TokenB {
    private String tipo;
    private String valor;
    private int linea;
    private int columna;

    public TokenB(String tipo, String valor, int linea, int columna) {
        this.tipo = tipo;
        this.valor = valor;
        this.linea = linea;
        this.columna = columna;
    }

    // Getters
    public String getTipo() { return tipo; }
    public String getValor() { return valor; }
    public int getLinea() { return linea; }
    public int getColumna() { return columna; }
}
