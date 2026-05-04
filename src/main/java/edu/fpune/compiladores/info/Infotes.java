package edu.fpune.compiladores.info;

import edu.fpune.compiladores.web.InfoBean;

public class Infotes {

    public static void main(String[] args) {

        // Crear el bean manualmente (fuera de JSF)
        InfoBean bean = new InfoBean();

        // Obtener la lista y mostrarla
        for (InfoCompilador info : bean.getFases()) {
            System.out.println("Fase: " + info.getFase());
            System.out.println("Descripción: " + info.getDescripcion());
            System.out.println("-----------------------------------");
        }
    }
}