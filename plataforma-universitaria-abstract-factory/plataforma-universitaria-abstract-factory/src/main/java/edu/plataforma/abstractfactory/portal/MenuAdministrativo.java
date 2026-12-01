package edu.plataforma.abstractfactory.portal;

import java.util.List;

/**
 * PRODUCTO CONCRETO (familia ADMINISTRATIVO): menú principal para personal administrativo.
 */
public class MenuAdministrativo implements MenuPrincipal {

    /** Opciones fijas del menú de este rol (lista inmutable). */
    private static final List<String> OPCIONES = List.of("Gestión de usuarios", "Reportes institucionales", "Control de inscripciones");

    @Override
    public String obtenerRol() {
        return "ADMINISTRATIVO";
    }

    @Override
    public List<String> obtenerOpciones() {
        return OPCIONES;
    }
}
