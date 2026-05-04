package edu.fpune.compiladores.sintactico;

import java.util.ArrayList;
import java.util.List;

public class NodoAST {
    private String tipo;
    private String valor;
    private List<NodoAST> hijos;
    private String simbolo;

    public String getSimbolo() {
        return simbolo;
    }


    public NodoAST(String tipo) {
        this(tipo, null);
    }

    public NodoAST(String tipo, String valor) {
        this.tipo = tipo;
        this.valor = valor;
        this.hijos = new ArrayList<>();
    }

    public String getTipo() {
        return tipo;
    }

    public String getValor() {
        return valor;
    }

    public List<NodoAST> getHijos() {
        return hijos;
    }

    public void agregarHijo(NodoAST hijo) {
        hijos.add(hijo);
    }

    @Override
    public String toString() {
        return imprimir("");
    }

    private String imprimir(String prefijo) {
        StringBuilder sb = new StringBuilder();
        sb.append(prefijo).append(tipo);
        if (valor != null) {
            sb.append(" (").append(valor).append(")");
        }
        sb.append("\n");
        for (NodoAST hijo : hijos) {
            sb.append(hijo.imprimir(prefijo + "  "));
        }
        return sb.toString();
    }
    public String getResultado() {
        boolean exitoso = false;
		if (exitoso) {
            return "Verificación semántica exitosa.";
        } else {
            CharSequence errores = null;
			return "Errores semánticos: " + String.join("; ", errores);
        }
    }
}
