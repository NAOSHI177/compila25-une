package edu.fpune.compiladores.gramaticas;

import java.util.ArrayList;
import java.util.List;

public class AnalizadorGramaticas2 {

	/**
	 * Método que intenta reconocer si el texto tiene forma de Gramática Libre de
	 * Contexto.
	 *
	 * Esta verificación es muy básica: - Cada línea debe tener una flecha -> - El
	 * lado izquierdo debe ser una sola letra mayúscula - El lado derecho no debe
	 * estar vacío
	 */
	public String detectarTipo(String textoGramatica) {
		String[] reglas = textoGramatica.split("\\R");
		boolean hayReglasValidas = false;

		for (String regla : reglas) {
			regla = regla.trim();

			if (regla.isEmpty()) {
				continue;
			}

			String[] partes = regla.split("->");

			if (partes.length != 2) {
				return "No clasificada";
			}

			String ladoIzquierdo = partes[0].trim();
			String ladoDerecho = partes[1].trim();

			if (!ladoIzquierdo.matches("[A-Z]")) {
				return "No clasificada";
			}

			if (ladoDerecho.isEmpty()) {
				return "No clasificada";
			}

			hayReglasValidas = true;
		}

		if (hayReglasValidas) {
			return "Posible Gramática Libre de Contexto";
		}

		return "No clasificada";
	}

	/**
	 * Genera derivaciones simples desde un símbolo inicial.
	 *
	 * Reglas del algoritmo: - Busca un no terminal presente en la cadena actual -
	 * Toma la primera alternativa de la producción - Reemplaza solo la primera
	 * aparición - Realiza como máximo 5 pasos
	 */
	public List<String> generarDerivaciones(String simboloInicial, String textoGramatica) {
		List<String> derivaciones = new ArrayList<>();

		String[] reglas = textoGramatica.split("\\R");
		String cadenaActual = simboloInicial;

		derivaciones.add("Paso 0: " + cadenaActual);

		for (int paso = 1; paso <= 5; paso++) {
			boolean seAplicoRegla = false;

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
				String producciones = partes[1].trim();

				if (cadenaActual.contains(noTerminal)) {
					String primeraAlternativa = producciones.split("\\|")[0].trim();

					cadenaActual = cadenaActual.replaceFirst(noTerminal, primeraAlternativa);

					derivaciones.add("Paso " + paso + ": " + cadenaActual);
					seAplicoRegla = true;
					break;
				}
			}

			if (!seAplicoRegla) {
				derivaciones.add("No se pudo aplicar ninguna regla más.");
				break;
			}
		}

		return derivaciones;
	}

	/**
	 * Muestra en consola la lista de derivaciones.
	 */
	public void mostrarDerivaciones(List<String> derivaciones) {
		for (String paso : derivaciones) {
			System.out.println(paso);
		}
	}

	/**
	 * Método principal para probar la clase.
	 */
	public static void main(String[] args) {
		AnalizadorGramaticas2 analizador = new AnalizadorGramaticas2();

		String gramatica = "E -> T\n" 
		                    + "T -> F\n" 
				            + "F -> id";

		System.out.println("=== GRAMÁTICA INGRESADA ===");
		System.out.println(gramatica);

		System.out.println("\n=== DETECCIÓN DEL TIPO ===");
		System.out.println(analizador.detectarTipo(gramatica));

		System.out.println("\n=== DERIVACIONES ===");
		List<String> derivaciones = analizador.generarDerivaciones("E", gramatica);
		analizador.mostrarDerivaciones(derivaciones);
		// Caso 2: Gramática simple de expresiones que termina en terminales
		
		
		String gr2 = "S -> A B\n" 
		             + "A -> a\n" 
				+ "B -> ";

		System.out.println("\n=== Caso 2 ===");
		System.out.println("Gramática:\n" + gr2);
		System.out.println("Tipo detectado: " + analizador.detectarTipo(gr2));

		List<String> deriv3 = analizador.generarDerivaciones("E", gr2);
		System.out.println("Derivaciones desde E:");
		deriv3.forEach(s -> System.out.println("  " + s));
	}
}