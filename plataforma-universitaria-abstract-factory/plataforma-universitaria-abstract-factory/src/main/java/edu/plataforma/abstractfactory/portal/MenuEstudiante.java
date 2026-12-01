package edu.plataforma.abstractfactory.portal;

import java.util.List;

/**
 * PRODUCTO CONCRETO (familia ESTUDIANTE): menú principal para estudiantes.
 */
public class MenuEstudiante implements MenuPrincipal {

    /** Opciones fijas del menú de este rol (lista inmutable). */
    private static final List<String> OPCIONES = List.of("Inscripción a materias", "Consulta de boleta", "Biblioteca digital");

    @Override
    public String obtenerRol() {
        return "ESTUDIANTE";
    }

    @Override
    public List<String> obtenerOpciones() {
        return OPCIONES;
    }
}
