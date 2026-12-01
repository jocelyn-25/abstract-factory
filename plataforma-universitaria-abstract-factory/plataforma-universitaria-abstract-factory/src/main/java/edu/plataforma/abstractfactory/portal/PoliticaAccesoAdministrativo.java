package edu.plataforma.abstractfactory.portal;

import java.util.Locale;
import java.util.Set;

/**
 * PRODUCTO CONCRETO (familia ADMINISTRATIVO): política de acceso para personal administrativo.
 */
public class PoliticaAccesoAdministrativo implements PoliticaAcceso {

    /** Módulos a los que este rol sí puede entrar. */
    private static final Set<String> MODULOS_PERMITIDOS = Set.of("USUARIOS", "REPORTES", "INSCRIPCION");

    @Override
    public String obtenerRol() {
        return "ADMINISTRATIVO";
    }

    @Override
    public boolean puedeAcceder(String modulo) {
        return modulo != null && MODULOS_PERMITIDOS.contains(modulo.trim().toUpperCase(Locale.ROOT));
    }
}
