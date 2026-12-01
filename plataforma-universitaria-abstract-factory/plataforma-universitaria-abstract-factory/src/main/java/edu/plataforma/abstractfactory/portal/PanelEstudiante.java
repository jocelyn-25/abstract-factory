package edu.plataforma.abstractfactory.portal;

/**
 * PRODUCTO CONCRETO (familia ESTUDIANTE): panel de bienvenida para estudiantes.
 */
public class PanelEstudiante implements PanelInicio {

    @Override
    public String obtenerRol() {
        return "ESTUDIANTE";
    }

    @Override
    public String renderizar(String nombreUsuario) {
        return "Bienvenido(a), " + nombreUsuario + ". Consulta tu boleta o inscríbete a tus materias.";
    }
}
