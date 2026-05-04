package edu.fpune.compiladores.gramaticas;

import java.util.ArrayList;
import java.util.List;

public class AnalizadorGramaticas {

    /**
     * Analiza de forma básica si el texto ingresado
     * tiene forma de Gramática Libre de Contexto.
     *
     * Criterios usados:
     * - Cada línea debe tener una producción con ->
     * - El lado izquierdo debe ser un solo símbolo mayúsculo
     * - El lado derecho no debe estar vacío
     *
     * Importante:
     * Este método NO clasifica formalmente la gramática.
     * Solo verifica una estructura mínima.
     */
    public String detectarTipo(String textoGramatica) {
        String[] lineas = textoGramatica.split("\\R");
        boolean existeAlMenosUnaReglaValida = false;

        for (String linea : lineas) {
            linea = linea.trim();

            // Ignorar líneas vacías
            if (linea.isEmpty()) {
                continue;
            }

            String[] partes = linea.split("->");

            // Debe existir exactamente una flecha
            if (partes.length != 2) {
                return "No clasificada";
            }

            String ladoIzquierdo = partes[0].trim();
            String ladoDerecho = partes[1].trim();

            // El lado izquierdo debe ser un único no terminal, por ejemplo: E, T, F
            if (!ladoIzquierdo.matches("[A-Z]")) {
                return "No clasificada";
            }

            // El lado derecho no puede estar vacío
            if (ladoDerecho.isEmpty()) {
                return "No clasificada";
            }

            existeAlMenosUnaReglaValida = true;
        }

        if (existeAlMenosUnaReglaValida) {
            return "Posible Gramática Libre de Contexto";
        }

        return "No clasificada";
    }

    /**
     * Genera una secuencia simple de derivaciones desde un símbolo inicial.
     *
     * Ejemplo de gramática:
     * E -> E+T | T
     * T -> T*F | F
     * F -> id
     *
     * Funcionamiento:
     * - Busca en la cadena actual un no terminal que tenga regla
     * - Toma solo la primera alternativa de producción
     * - Reemplaza solo la primera aparición encontrada
     * - Repite el proceso hasta un máximo de 5 pasos
     */
    public List<String> generarDerivaciones(String simboloInicial, String textoGramatica) {
        List<String> pasosDerivacion = new ArrayList<>();

        String[] reglas = textoGramatica.split("\\R");

        String cadenaActual = simboloInicial;
        pasosDerivacion.add(cadenaActual);

        for (int numeroPaso = 0; numeroPaso < 5; numeroPaso++) {
            boolean seAplicoAlgunaRegla = false;

            for (String regla : reglas) {
                regla = regla.trim();

                if (regla.isEmpty()) {
                    continue;
                }

                String[] partes = regla.split("->");

                if (partes.length != 2) {
                    continue;
                }

                String noTerminal = partes[0].trim();
                String ladoDerecho = partes[1].trim();

                // Si el no terminal aparece en la cadena actual, aplicamos su producción
                if (cadenaActual.contains(noTerminal)) {

                    // Si hay varias alternativas separadas por |,
                    // tomamos solamente la primera
                    String primeraProduccion = ladoDerecho.split("\\|")[0].trim();

                    // Reemplazamos solo la primera aparición
                    cadenaActual = cadenaActual.replaceFirst(noTerminal, primeraProduccion);

                    pasosDerivacion.add(cadenaActual);
                    seAplicoAlgunaRegla = true;
                    break;
                }
            }

            // Si ya no se pudo aplicar ninguna regla, termina la derivación
            if (!seAplicoAlgunaRegla) {
                break;
            }
        }

        return pasosDerivacion;
    }
}