package edu.plataforma.abstractfactory.portal;

import java.util.List;

/**
 * PRODUCTO CONCRETO (familia DOCENTE): menú principal para docentes.
 */
public class MenuDocente implements MenuPrincipal {

    /** Opciones fijas del menú de este rol (lista inmutable). */
    private static final List<String> OPCIONES = List.of("Pase de lista", "Captura de calificaciones", "Biblioteca digital");

    @Override
    public String obtenerRol() {
        return "DOCENTE";
    }

    @Override
    public List<String> obtenerOpciones() {
        return OPCIONES;
    }
}
