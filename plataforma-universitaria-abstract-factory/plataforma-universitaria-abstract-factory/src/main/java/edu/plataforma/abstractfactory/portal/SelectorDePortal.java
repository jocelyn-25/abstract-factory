package edu.plataforma.abstractfactory.portal;

/**
 * Elige la fábrica concreta según el rol del usuario.
 *
 * Es el ÚNICO lugar del sistema donde aparece un {@code switch} sobre el rol:
 * el resto del código recibe la {@link FabricaPortal} ya elegida y trabaja con
 * interfaces. Agregar un rol nuevo implica agregar su familia y un caso aquí.
 */
public final class SelectorDePortal {

    /** Clase de utilidad: no se instancia. */
    private SelectorDePortal() {
    }

    /**
     * @param rol rol del usuario que inicia sesión
     * @return la fábrica concreta de la familia de ese rol
     * @throws IllegalArgumentException si el rol es nulo
     */
    public static FabricaPortal obtenerFabrica(RolUsuario rol) {
        if (rol == null) {
            throw new IllegalArgumentException("El rol no puede ser nulo.");
        }
        return switch (rol) {
            case ESTUDIANTE -> new FabricaPortalEstudiante();
            case DOCENTE -> new FabricaPortalDocente();
            case ADMINISTRATIVO -> new FabricaPortalAdministrativo();
        };
    }
}
