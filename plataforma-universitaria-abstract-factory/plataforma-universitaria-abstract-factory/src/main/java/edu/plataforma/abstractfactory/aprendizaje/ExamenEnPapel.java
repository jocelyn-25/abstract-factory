package edu.plataforma.abstractfactory.aprendizaje;

/**
 * PRODUCTO CONCRETO (familia PRESENCIAL): evaluación presencial en el campus.
 */
public class ExamenEnPapel implements Evaluacion {

    @Override
    public String obtenerModalidad() {
        return "PRESENCIAL";
    }

    @Override
    public int obtenerDuracionMinutos() {
        return 90;
    }

    @Override
    public String aplicar(String materia) {
        return "Examen impreso de " + materia + ": se entregan hojas y se recogen en el aula.";
    }
}
