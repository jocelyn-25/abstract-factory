package edu.plataforma.abstractfactory.aplicacion;

import edu.plataforma.abstractfactory.aprendizaje.*;
import edu.plataforma.abstractfactory.portal.*;

import java.util.List;

/**
 * CLIENTE del patrón Abstract Factory: demuestra ambos casos de uso.
 *
 * Fíjate en que el código que USA los productos (PortalUniversitario y
 * ServicioDeClase) es idéntico para todas las familias; solo cambia la fábrica.
 */
public class AplicacionDemo {

    public static void main(String[] args) {
        demostrarPortal();
        demostrarEntornoDeAprendizaje();
    }

    /** Caso de uso 1: el mismo portal para tres roles distintos. */
    private static void demostrarPortal() {
        System.out.println("##### CASO DE USO 1: PORTAL SEGÚN EL ROL #####");

        for (RolUsuario rol : RolUsuario.values()) {
            // La fábrica se elige UNA vez; después todo el código es igual para cualquier rol.
            PortalUniversitario portal = new PortalUniversitario(SelectorDePortal.obtenerFabrica(rol));
            System.out.println(portal.iniciarSesion("Ana López"));
            System.out.println("  " + portal.intentarAcceder("BOLETA"));
            System.out.println("  " + portal.intentarAcceder("USUARIOS"));
            System.out.println();
        }
    }

    /** Caso de uso 2: la misma clase impartida de forma presencial y en línea. */
    private static void demostrarEntornoDeAprendizaje() {
        System.out.println("##### CASO DE USO 2: ENTORNO DE APRENDIZAJE #####");

        List<String> estudiantes = List.of("Ana López", "Luis Ramírez");
        FabricaEntornoAprendizaje[] fabricas = {
            new FabricaEntornoPresencial(), new FabricaEntornoEnLinea()
        };

        for (FabricaEntornoAprendizaje fabrica : fabricas) {
            ServicioDeClase servicio = new ServicioDeClase(fabrica);
            System.out.println("--- Modalidad " + servicio.obtenerModalidad() + " ---");
            servicio.impartirClase("Patrones de Diseño", estudiantes)
                    .forEach(linea -> System.out.println("  " + linea));
            System.out.println();
        }

        // Error controlado: una fábrica que mezcla modalidades es rechazada por el cliente.
        FabricaEntornoAprendizaje fabricaDefectuosa = new FabricaEntornoAprendizaje() {
            @Override public SalaDeClase crearSala() { return new AulaFisica(); }
            @Override public Evaluacion crearEvaluacion() { return new ExamenEnLinea(); }
            @Override public ControlAsistencia crearControlAsistencia() { return new AsistenciaPorLista(); }
        };
        try {
            new ServicioDeClase(fabricaDefectuosa);
        } catch (IllegalStateException error) {
            System.out.println("Error controlado -> " + error.getMessage());
        }
    }
}
