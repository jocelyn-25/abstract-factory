package edu.plataforma.abstractfactory.aprendizaje;

/**
 * PRODUCTO ABSTRACTO A (caso de uso 2): lugar donde se imparte la clase.
 */
public interface SalaDeClase {

    /** @return modalidad de la familia ("PRESENCIAL" o "EN LÍNEA") */
    String obtenerModalidad();

    /**
     * @param materia nombre de la materia que se imparte
     * @return descripción de cómo inicia la clase en este tipo de sala
     */
    String iniciarClase(String materia);
}
