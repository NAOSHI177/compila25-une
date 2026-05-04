package edu.fpune.compiladores.lexico;

import java.util.*;
import java.util.regex.*;

public class LexerConBuilder {

    private static final Set<String> PALABRAS_CLAVE = new HashSet<>(Arrays.asList(
        "if", "else", "while", "return"
    ));

    private static final Pattern PATRON = Pattern.compile(
        "(?<PALABRA>[a-zA-Z_][a-zA-Z_0-9]*)|" +
        "(?<NUMERO>\\d+)|" +
        "(?<OPERADOR>[+\\-*/=<>!])|" +
        "(?<DELIMITADOR>[;(){}])|" +
        "(?<ESPACIO>\\s+)|" +
        "(?<ERROR>.)"
    );

    public List<TokenB> analizar(String codigoFuente) {
        List<TokenB> tokens = new ArrayList<>();
        Matcher matcher = PATRON.matcher(codigoFuente);

        int linea = 1;
        int columna = 1;

        while (matcher.find()) {
            String lexema = matcher.group();
            TokenBuilder builder = new TokenBuilder()
                    .conValor(lexema)
                    .enLinea(linea)
                    .enColumna(columna);

            if (matcher.group("PALABRA") != null) {
                if (PALABRAS_CLAVE.contains(lexema)) {
                    builder.conTipo("PALABRA_CLAVE");
                } else {
                    builder.conTipo("IDENTIFICADOR");
                }
            } else if (matcher.group("NUMERO") != null) {
                builder.conTipo("NUMERO");
            } else if (matcher.group("OPERADOR") != null) {
                builder.conTipo("OPERADOR");
            } else if (matcher.group("DELIMITADOR") != null) {
                builder.conTipo("DELIMITADOR");
            } else if (matcher.group("ERROR") != null) {
                builder.conTipo("ERROR");
            }

            tokens.add(builder.build());

            // Actualizar línea y columna
            int saltos = countNewLines(lexema);
            if (saltos > 0) {
                linea += saltos;
                columna = lexema.length() - lexema.lastIndexOf('\n');
            } else {
                columna += lexema.length();
            }
        }

        return tokens;
    }

    private int countNewLines(String s) {
        int count = 0;
        for (char c : s.toCharArray()) {
            if (c == '\n') count++;
        }
        return count;
    }
}
