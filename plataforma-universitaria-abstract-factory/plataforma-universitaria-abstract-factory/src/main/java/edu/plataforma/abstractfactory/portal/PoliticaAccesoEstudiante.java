package edu.plataforma.abstractfactory.portal;

import java.util.Locale;
import java.util.Set;

/**
 * PRODUCTO CONCRETO (familia ESTUDIANTE): política de acceso para estudiantes.
 */
public class PoliticaAccesoEstudiante implements PoliticaAcceso {

    /** Módulos a los que este rol sí puede entrar. */
    private static final Set<String> MODULOS_PERMITIDOS = Set.of("INSCRIPCION", "BOLETA", "BIBLIOTECA");

    @Override
    public String obtenerRol() {
        return "ESTUDIANTE";
    }

    @Override
    public boolean puedeAcceder(String modulo) {
        return modulo != null && MODULOS_PERMITIDOS.contains(modulo.trim().toUpperCase(Locale.ROOT));
    }
}
