package edu.plataforma.abstractfactory.aprendizaje;

/**
 * PRODUCTO ABSTRACTO B (caso de uso 2): mecanismo de evaluación.
 */
public interface Evaluacion {

    /** @return modalidad de la familia ("PRESENCIAL" o "EN LÍNEA") */
    String obtenerModalidad();

    /** @return duración del examen en minutos */
    int obtenerDuracionMinutos();

    /**
     * @param materia materia que se evalúa
     * @return descripción de cómo se aplica la evaluación
     */
    String aplicar(String materia);
}
