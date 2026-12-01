package edu.plataforma.abstractfactory.aprendizaje;

/**
 * PRODUCTO CONCRETO (familia EN LÍNEA): sala de clase en línea.
 */
public class AulaVirtual implements SalaDeClase {

    @Override
    public String obtenerModalidad() {
        return "EN LÍNEA";
    }

    @Override
    public String iniciarClase(String materia) {
        return "Clase de " + materia + " por videoconferencia (el enlace se envía a los estudiantes).";
    }
}
