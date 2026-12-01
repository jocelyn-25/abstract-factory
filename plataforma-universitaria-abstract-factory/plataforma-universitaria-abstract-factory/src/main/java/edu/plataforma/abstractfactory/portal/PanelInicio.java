package edu.plataforma.abstractfactory.portal;

/**
 * PRODUCTO ABSTRACTO B (caso de uso 1): panel de bienvenida del portal.
 */
public interface PanelInicio {

    /** @return nombre del rol al que pertenece este panel */
    String obtenerRol();

    /**
     * Arma el mensaje de bienvenida del panel.
     *
     * @param nombreUsuario nombre de la persona que inició sesión
     * @return texto del panel de inicio
     */
    String renderizar(String nombreUsuario);
}
