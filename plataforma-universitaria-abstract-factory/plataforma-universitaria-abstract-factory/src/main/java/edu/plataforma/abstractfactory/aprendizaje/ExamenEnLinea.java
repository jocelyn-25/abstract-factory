package edu.plataforma.abstractfactory.aprendizaje;

/**
 * PRODUCTO CONCRETO (familia EN LÍNEA): evaluación en línea.
 */
public class ExamenEnLinea implements Evaluacion {

    @Override
    public String obtenerModalidad() {
        return "EN LÍNEA";
    }

    @Override
    public int obtenerDuracionMinutos() {
        return 60;
    }

    @Override
    public String aplicar(String materia) {
        return "Examen en plataforma de " + materia + ": cronómetro y navegador seguro.";
    }
}
