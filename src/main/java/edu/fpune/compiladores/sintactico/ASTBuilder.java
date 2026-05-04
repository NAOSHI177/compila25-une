package edu.fpune.compiladores.sintactico;


public class ASTBuilder {

    public static NodoAST asignacion(String id, NodoAST expr) {
        NodoAST nodo = new NodoAST("Asignacion");
        nodo.agregarHijo(new NodoAST("Identificador", id));
        nodo.agregarHijo(expr);
        return nodo;
    }

    public static NodoAST suma(NodoAST izq, NodoAST der) {
        NodoAST nodo = new NodoAST("Suma", "+");
        nodo.agregarHijo(izq);
        nodo.agregarHijo(der);
        return nodo;
    }

    public static NodoAST resta(NodoAST izq, NodoAST der) {
        NodoAST nodo = new NodoAST("Resta", "-");
        nodo.agregarHijo(izq);
        nodo.agregarHijo(der);
        return nodo;
    }

    public static NodoAST multiplicacion(NodoAST izq, NodoAST der) {
        NodoAST nodo = new NodoAST("Multiplicacion", "*");
        nodo.agregarHijo(izq);
        nodo.agregarHijo(der);
        return nodo;
    }

    public static NodoAST division(NodoAST izq, NodoAST der) {
        NodoAST nodo = new NodoAST("Division", "/");
        nodo.agregarHijo(izq);
        nodo.agregarHijo(der);
        return nodo;
    }

    public static NodoAST numero(String valor) {
        return new NodoAST("Numero", valor);
    }

    public static NodoAST identificador(String nombre) {
        return new NodoAST("Identificador", nombre);
    }

    public static NodoAST ifElse(NodoAST condicion, NodoAST bloqueIf, NodoAST bloqueElse) {
        NodoAST nodo = new NodoAST("If");
        nodo.agregarHijo(condicion);
        nodo.agregarHijo(bloqueIf);
        if (bloqueElse != null) nodo.agregarHijo(bloqueElse);
        return nodo;
    }

    public static NodoAST whileLoop(NodoAST condicion, NodoAST bloque) {
        NodoAST nodo = new NodoAST("While");
        nodo.agregarHijo(condicion);
        nodo.agregarHijo(bloque);
        return nodo;
    }

    public static NodoAST bloque() {
        return new NodoAST("Bloque");
    }

    public static NodoAST returnStmt(NodoAST expr) {
        NodoAST nodo = new NodoAST("Return");
        nodo.agregarHijo(expr);
        return nodo;
    }
}
