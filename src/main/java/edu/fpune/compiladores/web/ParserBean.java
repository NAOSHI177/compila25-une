package edu.fpune.compiladores.web;

import java.io.Serializable;
import java.util.List;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;

import edu.fpune.compiladores.lexico.Lexer;
import edu.fpune.compiladores.lexico.Token;
import edu.fpune.compiladores.sintactico.NodoAST;
import edu.fpune.compiladores.sintactico.Parser;

@Named
@ViewScoped
public class ParserBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private String codigoFuente;
    private String resultado;
    private String raizAST;
    private TreeNode treeRoot;

    public ParserBean() {
        treeRoot = new DefaultTreeNode("AST", null);
    }

    /** Analizar el código actual */
    public void analizar() {
        try {
            Lexer lexer = new Lexer();
            List<Token> tokens = lexer.analizar(codigoFuente);

            Parser parser = new Parser(tokens);
            NodoAST ast = parser.parse();

            resultado = "✔ Análisis sintáctico completado correctamente.";
            raizAST = ast.toString();  // Usamos el toString() de NodoAST

            // Construcción del árbol para PrimeFaces
            treeRoot = new DefaultTreeNode("AST", null);
            construirTree(ast, treeRoot);

        } catch (Exception e) {
            resultado = "❌ Error: " + e.getMessage();
            raizAST = null;
            treeRoot = new DefaultTreeNode("Error", null);
        }
    }

    /** Ejemplos predefinidos */
    public void ejemplo1() {
        codigoFuente = "x = 5 + 3;";
        analizar();
    }

    public void ejemplo2() {
        codigoFuente = "if (x > 0) { y = 1; } else { y = 2; }";
        analizar();
    }

    public void ejemplo3() {
        codigoFuente = "while (x < 10) { x = x + 1; }";
        analizar();
    }

    /** Construcción recursiva del TreeNode */
    private void construirTree(NodoAST nodo, TreeNode parent) {
        if (nodo == null) return;

        // Combinar tipo y valor para mostrar en el árbol
        String label = nodo.getTipo();
        if (nodo.getValor() != null) {
            label += " (" + nodo.getValor() + ")";
        }

        TreeNode actual = new DefaultTreeNode("default", label, parent);

        // Recorrer hijos y construir árbol recursivamente
        for (NodoAST hijo : nodo.getHijos()) {
            construirTree(hijo, actual);
        }
    }


    // --- Getters y Setters ---
    public String getCodigoFuente() { return codigoFuente; }
    public void setCodigoFuente(String codigoFuente) { this.codigoFuente = codigoFuente; }

    public String getResultado() { return resultado; }
    public String getRaizAST() { return raizAST; }

    public TreeNode getTreeRoot() { return treeRoot; }
    public void setTreeRoot(TreeNode treeRoot) { this.treeRoot = treeRoot; }
}
