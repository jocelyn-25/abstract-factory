package edu.plataforma.abstractfactory.aprendizaje;

/**
 * PRODUCTO CONCRETO (familia PRESENCIAL): sala de clase presencial en el campus.
 */
public class AulaFisica implements SalaDeClase {

    @Override
    public String obtenerModalidad() {
        return "PRESENCIAL";
    }

    @Override
    public String iniciarClase(String materia) {
        return "Clase de " + materia + " en el aula física del campus (pizarrón y proyector).";
    }
}
