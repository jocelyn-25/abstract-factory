package edu.plataforma.abstractfactory.portal;

/**
 * FÁBRICA ABSTRACTA (Abstract Factory) del caso de uso 1.
 *
 * Declara un método de creación por cada TIPO de producto del portal. Cada
 * fábrica concreta (una por rol) implementa los tres métodos y devuelve
 * productos de su misma familia, de modo que nunca se mezclen, por ejemplo,
 * un menú de estudiante con la política de acceso de un administrativo.
 */
public interface FabricaPortal {

    /** @return el menú principal de la familia de esta fábrica */
    MenuPrincipal crearMenu();

    /** @return el panel de inicio de la familia de esta fábrica */
    PanelInicio crearPanel();

    /** @return la política de acceso de la familia de esta fábrica */
    PoliticaAcceso crearPolitica();
}
