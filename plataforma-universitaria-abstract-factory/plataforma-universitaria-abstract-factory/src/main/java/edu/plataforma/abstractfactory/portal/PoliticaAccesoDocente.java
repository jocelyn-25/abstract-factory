package edu.plataforma.abstractfactory.portal;

import java.util.Locale;
import java.util.Set;

/**
 * PRODUCTO CONCRETO (familia DOCENTE): política de acceso para docentes.
 */
public class PoliticaAccesoDocente implements PoliticaAcceso {

    /** Módulos a los que este rol sí puede entrar. */
    private static final Set<String> MODULOS_PERMITIDOS = Set.of("LISTAS", "CAPTURA_CALIFICACIONES", "BIBLIOTECA");

    @Override
    public String obtenerRol() {
        return "DOCENTE";
    }

    @Override
    public boolean puedeAcceder(String modulo) {
        return modulo != null && MODULOS_PERMITIDOS.contains(modulo.trim().toUpperCase(Locale.ROOT));
    }
}
