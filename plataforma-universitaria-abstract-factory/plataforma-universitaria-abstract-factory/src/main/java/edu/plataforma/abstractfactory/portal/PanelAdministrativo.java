package edu.plataforma.abstractfactory.portal;

/**
 * PRODUCTO CONCRETO (familia ADMINISTRATIVO): panel de bienvenida para personal administrativo.
 */
public class PanelAdministrativo implements PanelInicio {

    @Override
    public String obtenerRol() {
        return "ADMINISTRATIVO";
    }

    @Override
    public String renderizar(String nombreUsuario) {
        return "Bienvenido(a), " + nombreUsuario + ". Administra usuarios y revisa los reportes institucionales.";
    }
}
