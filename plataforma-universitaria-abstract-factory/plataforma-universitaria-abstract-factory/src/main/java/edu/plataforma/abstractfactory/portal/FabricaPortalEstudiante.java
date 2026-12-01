package edu.plataforma.abstractfactory.portal;

/**
 * FÁBRICA CONCRETA: produce la familia COMPLETA de productos del portal del rol ESTUDIANTE.
 * Como los tres productos salen de esta misma fábrica, siempre son compatibles entre sí.
 */
public class FabricaPortalEstudiante implements FabricaPortal {

    @Override
    public MenuPrincipal crearMenu() {
        return new MenuEstudiante();
    }

    @Override
    public PanelInicio crearPanel() {
        return new PanelEstudiante();
    }

    @Override
    public PoliticaAcceso crearPolitica() {
        return new PoliticaAccesoEstudiante();
    }
}
