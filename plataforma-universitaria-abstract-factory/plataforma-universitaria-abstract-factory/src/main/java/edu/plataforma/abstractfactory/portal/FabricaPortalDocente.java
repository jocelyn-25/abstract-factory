package edu.plataforma.abstractfactory.portal;

/**
 * FÁBRICA CONCRETA: produce la familia COMPLETA de productos del portal del rol DOCENTE.
 * Como los tres productos salen de esta misma fábrica, siempre son compatibles entre sí.
 */
public class FabricaPortalDocente implements FabricaPortal {

    @Override
    public MenuPrincipal crearMenu() {
        return new MenuDocente();
    }

    @Override
    public PanelInicio crearPanel() {
        return new PanelDocente();
    }

    @Override
    public PoliticaAcceso crearPolitica() {
        return new PoliticaAccesoDocente();
    }
}
