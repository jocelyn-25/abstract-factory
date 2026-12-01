package edu.plataforma.abstractfactory.portal;

/**
 * PRODUCTO ABSTRACTO C (caso de uso 1): política que decide a qué módulos
 * puede entrar cada rol.
 */
public interface PoliticaAcceso {

    /** @return nombre del rol al que pertenece esta política */
    String obtenerRol();

    /**
     * @param modulo nombre del módulo (por ejemplo, "BOLETA"); no distingue mayúsculas
     * @return {@code true} si el rol puede entrar al módulo
     */
    boolean puedeAcceder(String modulo);
}
