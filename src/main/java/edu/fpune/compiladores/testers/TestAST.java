package edu.fpune.compiladores.testers;

import edu.fpune.compiladores.sintactico.NodoAST;

public class TestAST {
    public static void main(String[] args) {
        // Nodo hoja: literal 5
        NodoAST hoja1 = new NodoAST("Literal", "5");

        // Nodo hoja: literal 3
        NodoAST hoja2 = new NodoAST("Literal", "3");

        // Nodo interno: Suma
        NodoAST suma = new NodoAST("Suma");
        suma.agregarHijo(hoja1);
        suma.agregarHijo(hoja2);

        // Nodo raíz: Expresión
        NodoAST raiz = new NodoAST("Expresion");
        raiz.agregarHijo(suma);

        // Imprimir el árbol
        System.out.println(raiz);
    }
}