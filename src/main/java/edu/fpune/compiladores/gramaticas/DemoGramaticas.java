package edu.fpune.compiladores.gramaticas;

import java.util.List;

public class DemoGramaticas {

    public static void main(String[] args) {
        AnalizadorGramaticas ag = new AnalizadorGramaticas();

        // Caso 1: gramática simple S -> AB, A -> a, B -> b
        String gr1 =
                "S -> A B\n" +
                "A -> a\n" +
                "B -> b\n";

        System.out.println("=== Caso 1 ===");
        System.out.println("Gramática:\n" + gr1);
        System.out.println("Tipo detectado: " + ag.detectarTipo(gr1));

        List<String> deriv1 = ag.generarDerivaciones("S", gr1);
        System.out.println("Derivaciones desde S:");
        deriv1.forEach(s -> System.out.println("  " + s));

        // Caso 2: gramática de expresiones E, T, F
        String gr2 =
                "E -> E+T | T\n" +
                "T -> T*F | F\n" +
                "F -> id\n";

        System.out.println("\n=== Caso 2 ===");
        System.out.println("Gramática:\n" + gr2);
        System.out.println("Tipo detectado: " + ag.detectarTipo(gr2));

        List<String> deriv2 = ag.generarDerivaciones("E", gr2);
        System.out.println("Derivaciones desde E:");
        deriv2.forEach(s -> System.out.println("  " + s));
       
     // Caso 3: Gramática simple de expresiones que termina en terminales
        String gr3 =
                "E -> T + T\n" +
                "T -> F\n" +
                "F -> id\n";

        System.out.println("\n=== Caso 3 ===");
        System.out.println("Gramática:\n" + gr3);
        System.out.println("Tipo detectado: " + ag.detectarTipo(gr3));

        List<String> deriv3 = ag.generarDerivaciones("E", gr3);
        System.out.println("Derivaciones desde E:");
        deriv3.forEach(s -> System.out.println("  " + s));
    }
    
}