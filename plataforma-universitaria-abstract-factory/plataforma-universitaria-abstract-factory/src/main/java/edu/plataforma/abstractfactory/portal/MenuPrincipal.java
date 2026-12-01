package edu.plataforma.abstractfactory.portal;

import java.util.List;

/**
 * PRODUCTO ABSTRACTO A (caso de uso 1): menú principal del portal.
 * Cada familia (rol) ofrece opciones distintas.
 */
public interface MenuPrincipal {

    /** @return nombre del rol al que pertenece este menú (por ejemplo, "ESTUDIANTE") */
    String obtenerRol();

    /** @return opciones del menú, en el orden en que se muestran */
    List<String> obtenerOpciones();
}
