package edu.plataforma.abstractfactory;

import edu.plataforma.abstractfactory.aprendizaje.*;
import edu.plataforma.abstractfactory.portal.*;

import java.util.List;

/**
 * Pruebas automáticas del patrón Abstract Factory.
 *
 * No usa librerías externas (JUnit): se ejecuta con solo el JDK. Si alguna
 * prueba falla, el programa termina con código 1 y el flujo agéntico se detiene.
 */
public class PruebasAbstractFactory {

    private static int pruebasEjecutadas = 0;
    private static int pruebasFallidas = 0;

    public static void main(String[] args) {
        // ---- Caso de uso 1: portal por rol ----
        ejecutar("Cada fábrica de portal produce productos de su propio rol", PruebasAbstractFactory::fabricasPortalProducenSuRol);
        ejecutar("El selector entrega la fábrica correcta por rol", PruebasAbstractFactory::selectorEntregaFabricaCorrecta);
        ejecutar("El selector rechaza un rol nulo", PruebasAbstractFactory::selectorRechazaRolNulo);
        ejecutar("Los menús de los tres roles son distintos", PruebasAbstractFactory::menusDistintosPorRol);
        ejecutar("Las políticas de acceso restringen por rol", PruebasAbstractFactory::politicasRestringenPorRol);
        ejecutar("La política no distingue mayúsculas y rechaza nulos", PruebasAbstractFactory::politicaNormalizaModulo);
        ejecutar("El panel de inicio incluye el nombre del usuario", PruebasAbstractFactory::panelIncluyeNombre);
        ejecutar("El portal muestra menú y concede/deniega accesos", PruebasAbstractFactory::portalMuestraMenuYAccesos);
        ejecutar("El portal rechaza una fábrica nula", PruebasAbstractFactory::portalRechazaFabricaNula);
        ejecutar("El portal detecta una fábrica que mezcla roles", PruebasAbstractFactory::portalDetectaMezclaDeRoles);
        ejecutar("Cada llamada a la fábrica crea productos nuevos", PruebasAbstractFactory::fabricaCreaInstanciasNuevas);

        // ---- Caso de uso 2: entorno de aprendizaje ----
        ejecutar("La fábrica presencial produce una familia coherente", PruebasAbstractFactory::familiaPresencialCoherente);
        ejecutar("La fábrica en línea produce una familia coherente", PruebasAbstractFactory::familiaEnLineaCoherente);
        ejecutar("Cada fábrica de entorno produce sus clases concretas", PruebasAbstractFactory::fabricasEntornoProducenClasesConcretas);
        ejecutar("Una clase presencial usa herramientas presenciales", PruebasAbstractFactory::claseConEntornoPresencial);
        ejecutar("La misma clase en línea usa herramientas en línea", PruebasAbstractFactory::claseConEntornoEnLinea);
        ejecutar("Las evaluaciones duran distinto según la modalidad", PruebasAbstractFactory::evaluacionesDuranDistinto);
        ejecutar("El servicio rechaza una fábrica que mezcla modalidades", PruebasAbstractFactory::servicioRechazaFamiliaMezclada);
        ejecutar("El servicio valida materia y estudiantes", PruebasAbstractFactory::servicioValidaDatos);
        ejecutar("El servicio rechaza una fábrica nula", PruebasAbstractFactory::servicioRechazaFabricaNula);

        System.out.println("\nResumen: " + pruebasEjecutadas + " pruebas, "
            + (pruebasEjecutadas - pruebasFallidas) + " correctas, " + pruebasFallidas + " fallidas.");
        if (pruebasFallidas > 0) {
            System.exit(1);
        }
    }

    // ================= Infraestructura mínima de pruebas =================

    @FunctionalInterface
    private interface Prueba { void correr() throws Exception; }

    private static void ejecutar(String nombre, Prueba prueba) {
        pruebasEjecutadas++;
        try {
            prueba.correr();
            System.out.println("  [OK]    " + nombre);
        } catch (Throwable error) {
            pruebasFallidas++;
            System.out.println("  [FALLO] " + nombre + " -> " + error);
        }
    }

    private static void verificar(boolean condicion, String mensaje) {
        if (!condicion) throw new AssertionError(mensaje);
    }

    private static void esperarExcepcion(Class<? extends Throwable> tipo, Prueba bloque) {
        try {
            bloque.correr();
        } catch (Throwable error) {
            verificar(tipo.isInstance(error),
                "Se esperaba " + tipo.getSimpleName() + " pero fue " + error.getClass().getSimpleName());
            return;
        }
        throw new AssertionError("Se esperaba la excepción " + tipo.getSimpleName() + " y no ocurrió.");
    }

    // ================= Pruebas: portal =================

    private static void fabricasPortalProducenSuRol() {
        for (RolUsuario rol : RolUsuario.values()) {
            FabricaPortal fabrica = SelectorDePortal.obtenerFabrica(rol);
            verificar(fabrica.crearMenu().obtenerRol().equals(rol.name()), "Menú de otro rol: " + rol);
            verificar(fabrica.crearPanel().obtenerRol().equals(rol.name()), "Panel de otro rol: " + rol);
            verificar(fabrica.crearPolitica().obtenerRol().equals(rol.name()), "Política de otro rol: " + rol);
        }
    }

    private static void selectorEntregaFabricaCorrecta() {
        verificar(SelectorDePortal.obtenerFabrica(RolUsuario.ESTUDIANTE) instanceof FabricaPortalEstudiante, "Estudiante");
        verificar(SelectorDePortal.obtenerFabrica(RolUsuario.DOCENTE) instanceof FabricaPortalDocente, "Docente");
        verificar(SelectorDePortal.obtenerFabrica(RolUsuario.ADMINISTRATIVO) instanceof FabricaPortalAdministrativo, "Administrativo");
    }

    private static void selectorRechazaRolNulo() {
        esperarExcepcion(IllegalArgumentException.class, () -> SelectorDePortal.obtenerFabrica(null));
    }

    private static void menusDistintosPorRol() {
        List<String> estudiante = new FabricaPortalEstudiante().crearMenu().obtenerOpciones();
        List<String> docente = new FabricaPortalDocente().crearMenu().obtenerOpciones();
        List<String> administrativo = new FabricaPortalAdministrativo().crearMenu().obtenerOpciones();
        verificar(!estudiante.equals(docente) && !docente.equals(administrativo) && !estudiante.equals(administrativo),
            "Los menús deben ser distintos");
        verificar(estudiante.contains("Consulta de boleta"), "Falta la boleta en el menú del estudiante");
        verificar(docente.contains("Pase de lista"), "Falta el pase de lista en el menú del docente");
        verificar(administrativo.contains("Gestión de usuarios"), "Falta la gestión de usuarios");
        esperarExcepcion(UnsupportedOperationException.class, () -> estudiante.add("intruso"));
    }

    private static void politicasRestringenPorRol() {
        PoliticaAcceso estudiante = new PoliticaAccesoEstudiante();
        PoliticaAcceso docente = new PoliticaAccesoDocente();
        PoliticaAcceso administrativo = new PoliticaAccesoAdministrativo();
        verificar(estudiante.puedeAcceder("BOLETA") && !estudiante.puedeAcceder("USUARIOS"), "Estudiante");
        verificar(docente.puedeAcceder("LISTAS") && !docente.puedeAcceder("REPORTES"), "Docente");
        verificar(administrativo.puedeAcceder("REPORTES") && !administrativo.puedeAcceder("BOLETA"), "Administrativo");
    }

    private static void politicaNormalizaModulo() {
        PoliticaAcceso estudiante = new PoliticaAccesoEstudiante();
        verificar(estudiante.puedeAcceder("  boleta "), "Debía ignorar mayúsculas y espacios");
        verificar(!estudiante.puedeAcceder(null), "Un módulo nulo no debe tener acceso");
    }

    private static void panelIncluyeNombre() {
        for (RolUsuario rol : RolUsuario.values()) {
            String texto = SelectorDePortal.obtenerFabrica(rol).crearPanel().renderizar("Ana López");
            verificar(texto.contains("Ana López"), "El panel de " + rol + " no incluye el nombre");
        }
    }

    private static void portalMuestraMenuYAccesos() {
        PortalUniversitario portal = new PortalUniversitario(new FabricaPortalDocente());
        String sesion = portal.iniciarSesion("Mtro. Pérez");
        verificar(portal.obtenerRol().equals("DOCENTE"), "Rol del portal");
        verificar(sesion.contains("Mtro. Pérez") && sesion.contains("Captura de calificaciones"), "Sesión incompleta");
        verificar(portal.intentarAcceder("LISTAS").contains("CONCEDIDO"), "Debía conceder LISTAS");
        verificar(portal.intentarAcceder("USUARIOS").contains("DENEGADO"), "Debía denegar USUARIOS");
    }

    private static void portalRechazaFabricaNula() {
        esperarExcepcion(NullPointerException.class, () -> new PortalUniversitario(null));
    }

    private static void portalDetectaMezclaDeRoles() {
        // Fábrica defectuosa: menú de estudiante con panel de docente y política de administrativo.
        FabricaPortal mezclada = new FabricaPortal() {
            @Override public MenuPrincipal crearMenu() { return new MenuEstudiante(); }
            @Override public PanelInicio crearPanel() { return new PanelDocente(); }
            @Override public PoliticaAcceso crearPolitica() { return new PoliticaAccesoAdministrativo(); }
        };
        esperarExcepcion(IllegalStateException.class, () -> new PortalUniversitario(mezclada));
    }

    private static void fabricaCreaInstanciasNuevas() {
        FabricaPortal fabrica = new FabricaPortalEstudiante();
        verificar(fabrica.crearPanel() != fabrica.crearPanel(), "Cada llamada debe crear un objeto nuevo");
    }

    // ================= Pruebas: entorno de aprendizaje =================

    private static void verificarFamilia(FabricaEntornoAprendizaje fabrica, String modalidadEsperada) {
        verificar(fabrica.crearSala().obtenerModalidad().equals(modalidadEsperada), "Sala");
        verificar(fabrica.crearEvaluacion().obtenerModalidad().equals(modalidadEsperada), "Evaluación");
        verificar(fabrica.crearControlAsistencia().obtenerModalidad().equals(modalidadEsperada), "Asistencia");
    }

    private static void familiaPresencialCoherente() {
        verificarFamilia(new FabricaEntornoPresencial(), "PRESENCIAL");
    }

    private static void familiaEnLineaCoherente() {
        verificarFamilia(new FabricaEntornoEnLinea(), "EN LÍNEA");
    }

    private static void fabricasEntornoProducenClasesConcretas() {
        FabricaEntornoAprendizaje presencial = new FabricaEntornoPresencial();
        verificar(presencial.crearSala() instanceof AulaFisica, "AulaFisica");
        verificar(presencial.crearEvaluacion() instanceof ExamenEnPapel, "ExamenEnPapel");
        verificar(presencial.crearControlAsistencia() instanceof AsistenciaPorLista, "AsistenciaPorLista");
        FabricaEntornoAprendizaje enLinea = new FabricaEntornoEnLinea();
        verificar(enLinea.crearSala() instanceof AulaVirtual, "AulaVirtual");
        verificar(enLinea.crearEvaluacion() instanceof ExamenEnLinea, "ExamenEnLinea");
        verificar(enLinea.crearControlAsistencia() instanceof AsistenciaPorConexion, "AsistenciaPorConexion");
    }

    private static void claseConEntornoPresencial() {
        List<String> registro = new ServicioDeClase(new FabricaEntornoPresencial())
            .impartirClase("Patrones", List.of("Ana", "Luis"));
        verificar(registro.size() == 4, "Debía haber sala + 2 asistencias + evaluación");
        verificar(registro.get(0).contains("aula física"), "Sala presencial");
        verificar(registro.get(1).contains("lista impresa") && registro.get(2).contains("Luis"), "Asistencia presencial");
        verificar(registro.get(3).contains("Examen impreso") && registro.get(3).contains("90 min"), "Evaluación presencial");
    }

    private static void claseConEntornoEnLinea() {
        List<String> registro = new ServicioDeClase(new FabricaEntornoEnLinea())
            .impartirClase("Patrones", List.of("Ana"));
        verificar(registro.get(0).contains("videoconferencia"), "Sala en línea");
        verificar(registro.get(1).contains("conexión"), "Asistencia en línea");
        verificar(registro.get(2).contains("navegador seguro") && registro.get(2).contains("60 min"), "Evaluación en línea");
    }

    private static void evaluacionesDuranDistinto() {
        int presencial = new FabricaEntornoPresencial().crearEvaluacion().obtenerDuracionMinutos();
        int enLinea = new FabricaEntornoEnLinea().crearEvaluacion().obtenerDuracionMinutos();
        verificar(presencial == 90 && enLinea == 60, "Duraciones esperadas 90 y 60");
    }

    private static void servicioRechazaFamiliaMezclada() {
        FabricaEntornoAprendizaje mezclada = new FabricaEntornoAprendizaje() {
            @Override public SalaDeClase crearSala() { return new AulaFisica(); }
            @Override public Evaluacion crearEvaluacion() { return new ExamenEnLinea(); }
            @Override public ControlAsistencia crearControlAsistencia() { return new AsistenciaPorLista(); }
        };
        esperarExcepcion(IllegalStateException.class, () -> new ServicioDeClase(mezclada));
    }

    private static void servicioValidaDatos() {
        ServicioDeClase servicio = new ServicioDeClase(new FabricaEntornoPresencial());
        esperarExcepcion(IllegalArgumentException.class, () -> servicio.impartirClase(" ", List.of("Ana")));
        esperarExcepcion(IllegalArgumentException.class, () -> servicio.impartirClase("Patrones", List.of()));
        esperarExcepcion(IllegalArgumentException.class, () -> servicio.impartirClase("Patrones", null));
    }

    private static void servicioRechazaFabricaNula() {
        esperarExcepcion(NullPointerException.class, () -> new ServicioDeClase(null));
    }
}
