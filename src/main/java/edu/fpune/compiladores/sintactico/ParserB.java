package edu.fpune.compiladores.sintactico;

import java.util.List;
import edu.fpune.compiladores.lexico.Token;

public class ParserB {
    private List<Token> tokens;
    private int posicion = 0;
    private Token tokenActual;

    public ParserB(List<Token> tokens) {
        this.tokens = tokens;
        this.tokenActual = tokens.get(posicion);
    }

    public NodoAST parse() {
        NodoAST raiz = ASTBuilder.bloque();
        while (posicion < tokens.size()) {
            raiz.agregarHijo(sentencia());
        }
        return raiz;
    }

    private NodoAST sentencia() {
        if (esPalabraClave("if")) return sentenciaIf();
        if (esPalabraClave("while")) return sentenciaWhile();
        if (esPalabraClave("return")) return sentenciaReturn();
        if (tokenActual.getTipo().equals("IDENTIFICADOR")) return asignacion();
        error("Sentencia no reconocida");
        return null;
    }

    private NodoAST sentenciaIf() {
        consumir("if", "Se esperaba 'if'");
        consumir("(", "Se esperaba '('");
        NodoAST condicion = expresion();
        consumir(")", "Se esperaba ')'");
        NodoAST bloqueIf = bloque();
        NodoAST bloqueElse = null;
        if (esPalabraClave("else")) {
            consumir("else", "Se esperaba 'else'");
            bloqueElse = bloque();
        }
        return ASTBuilder.ifElse(condicion, bloqueIf, bloqueElse);
    }

    private NodoAST sentenciaWhile() {
        consumir("while", "Se esperaba 'while'");
        consumir("(", "Se esperaba '('");
        NodoAST condicion = expresion();
        consumir(")", "Se esperaba ')'");
        NodoAST bloque = bloque();
        return ASTBuilder.whileLoop(condicion, bloque);
    }

    private NodoAST sentenciaReturn() {
        consumir("return", "Se esperaba 'return'");
        NodoAST expr = expresion();
        consumir(";", "Se esperaba ';'");
        return ASTBuilder.returnStmt(expr);
    }

    private NodoAST bloque() {
        NodoAST nodoBloque = ASTBuilder.bloque();
        consumir("{", "Se esperaba '{'");
        while (!tokenActual.getValor().equals("}")) {
            nodoBloque.agregarHijo(sentencia());
        }
        consumir("}", "Se esperaba '}'");
        return nodoBloque;
    }

    private NodoAST asignacion() {
        String id = tokenActual.getValor();
        avanzar();
        consumir("=", "Se esperaba '='");
        NodoAST expr = expresion();
        consumir(";", "Se esperaba ';'");
        return ASTBuilder.asignacion(id, expr);
    }

    private NodoAST expresion() {
        NodoAST izq = termino();
        while (esOperador("+", "-")) {
            String op = tokenActual.getValor();
            avanzar();
            NodoAST der = termino();
            izq = op.equals("+") ? ASTBuilder.suma(izq, der) : ASTBuilder.resta(izq, der);
        }
        return izq;
    }

    private NodoAST termino() {
        NodoAST izq = factor();
        while (esOperador("*", "/")) {
            String op = tokenActual.getValor();
            avanzar();
            NodoAST der = factor();
            izq = op.equals("*") ? ASTBuilder.multiplicacion(izq, der) : ASTBuilder.division(izq, der);
        }
        return izq;
    }

    private NodoAST factor() {
        if (tokenActual.getTipo().equals("NUMERO")) {
            NodoAST nodo = ASTBuilder.numero(tokenActual.getValor());
            avanzar();
            return nodo;
        } else if (tokenActual.getTipo().equals("IDENTIFICADOR")) {
            NodoAST nodo = ASTBuilder.identificador(tokenActual.getValor());
            avanzar();
            return nodo;
        } else if (tokenActual.getValor().equals("(")) {
            avanzar();
            NodoAST nodo = expresion();
            consumir(")", "Se esperaba ')'");
            return nodo;
        } else {
            error("Factor inválido");
            return null;
        }
    }

    // utilidades
    private void consumir(String esperado, String mensaje) {
        if (!tokenActual.getValor().equals(esperado)) {
            error(mensaje);
        }
        avanzar();
    }

    private boolean esPalabraClave(String kw) {
        return tokenActual.getTipo().equals("PALABRA_CLAVE") && tokenActual.getValor().equals(kw);
    }

    private boolean esOperador(String... ops) {
        for (String op : ops) {
            if (tokenActual.getValor().equals(op)) return true;
        }
        return false;
    }

    private void avanzar() {
        posicion++;
        if (posicion < tokens.size()) {
            tokenActual = tokens.get(posicion);
        }
    }

    private void error(String mensaje) {
        throw new RuntimeException(mensaje + " (token: " + tokenActual.getValor() + ")");
    }
}
