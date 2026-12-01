package edu.plataforma.abstractfactory.portal;

/**
 * FÁBRICA CONCRETA: produce la familia COMPLETA de productos del portal del rol ADMINISTRATIVO.
 * Como los tres productos salen de esta misma fábrica, siempre son compatibles entre sí.
 */
public class FabricaPortalAdministrativo implements FabricaPortal {

    @Override
    public MenuPrincipal crearMenu() {
        return new MenuAdministrativo();
    }

    @Override
    public PanelInicio crearPanel() {
        return new PanelAdministrativo();
    }

    @Override
    public PoliticaAcceso crearPolitica() {
        return new PoliticaAccesoAdministrativo();
    }
}
