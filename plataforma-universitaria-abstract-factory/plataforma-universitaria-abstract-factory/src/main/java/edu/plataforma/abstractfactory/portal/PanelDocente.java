package edu.plataforma.abstractfactory.portal;

/**
 * PRODUCTO CONCRETO (familia DOCENTE): panel de bienvenida para docentes.
 */
public class PanelDocente implements PanelInicio {

    @Override
    public String obtenerRol() {
        return "DOCENTE";
    }

    @Override
    public String renderizar(String nombreUsuario) {
        return "Bienvenido(a), profesor(a) " + nombreUsuario + ". Pasa lista y captura calificaciones de tus grupos.";
    }
}
