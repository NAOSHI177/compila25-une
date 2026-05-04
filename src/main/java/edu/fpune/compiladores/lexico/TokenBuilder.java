package edu.fpune.compiladores.lexico;

public class TokenBuilder {
    private String tipo;
    private String valor;
    private int linea;
    private int columna;

    public TokenBuilder conTipo(String tipo) {
        this.tipo = tipo;
        return this;
    }

    public TokenBuilder conValor(String valor) {
        this.valor = valor;
        return this;
    }

    public TokenBuilder enLinea(int linea) {
        this.linea = linea;
        return this;
    }

    public TokenBuilder enColumna(int columna) {
        this.columna = columna;
        return this;
    }

    public TokenB build() {
        return new TokenB(tipo, valor, linea, columna);
    }
}
