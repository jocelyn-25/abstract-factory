package edu.plataforma.abstractfactory.portal;

import java.util.Objects;

/**
 * CLIENTE del caso de uso 1.
 *
 * Arma el portal pidiendo a la fábrica abstracta TODOS sus productos. No conoce
 * ninguna clase concreta: por eso el mismo código sirve para estudiantes,
 * docentes y administrativos con solo cambiar la fábrica recibida.
 */
public class PortalUniversitario {

    private final MenuPrincipal menu;
    private final PanelInicio panel;
    private final PoliticaAcceso politica;

    /**
     * @param fabrica fábrica de la familia (rol) que se desea mostrar
     * @throws NullPointerException si la fábrica es nula
     * @throws IllegalStateException si los productos de la fábrica no son del mismo rol
     */
    public PortalUniversitario(FabricaPortal fabrica) {
        Objects.requireNonNull(fabrica, "La fábrica del portal no puede ser nula.");
        this.menu = fabrica.crearMenu();
        this.panel = fabrica.crearPanel();
        this.politica = fabrica.crearPolitica();

        // Verificación de coherencia: los tres productos deben pertenecer a la misma familia.
        if (!menu.obtenerRol().equals(panel.obtenerRol()) || !menu.obtenerRol().equals(politica.obtenerRol())) {
            throw new IllegalStateException("La fábrica mezcló productos de roles distintos.");
        }
    }

    /** @return rol del portal (el de su familia de productos) */
    public String obtenerRol() {
        return menu.obtenerRol();
    }

    /**
     * Simula el inicio de sesión: muestra el panel y el menú del rol.
     *
     * @param nombreUsuario nombre de la persona
     * @return texto con la bienvenida y las opciones del menú
     */
    public String iniciarSesion(String nombreUsuario) {
        StringBuilder texto = new StringBuilder();
        texto.append("[").append(obtenerRol()).append("] ").append(panel.renderizar(nombreUsuario)).append('\n');
        texto.append("  Menú:");
        for (String opcion : menu.obtenerOpciones()) {
            texto.append("\n   - ").append(opcion);
        }
        return texto.toString();
    }

    /**
     * Intenta entrar a un módulo aplicando la política de acceso del rol.
     *
     * @param modulo nombre del módulo solicitado
     * @return mensaje de acceso concedido o denegado
     */
    public String intentarAcceder(String modulo) {
        return politica.puedeAcceder(modulo)
            ? "Acceso CONCEDIDO al módulo " + modulo + " (" + obtenerRol() + ")"
            : "Acceso DENEGADO al módulo " + modulo + " (" + obtenerRol() + ")";
    }
}
