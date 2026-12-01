package edu.plataforma.abstractfactory.aprendizaje;

/**
 * FÁBRICA ABSTRACTA (Abstract Factory) del caso de uso 2.
 *
 * Una clase solo funciona bien si sus herramientas son de la misma modalidad
 * (un aula virtual con examen en línea y asistencia por conexión). Esta interfaz
 * garantiza que quien la use obtenga siempre una FAMILIA coherente.
 */
public interface FabricaEntornoAprendizaje {

    /** @return la sala de clase de la modalidad de esta fábrica */
    SalaDeClase crearSala();

    /** @return la evaluación de la modalidad de esta fábrica */
    Evaluacion crearEvaluacion();

    /** @return el control de asistencia de la modalidad de esta fábrica */
    ControlAsistencia crearControlAsistencia();
}
