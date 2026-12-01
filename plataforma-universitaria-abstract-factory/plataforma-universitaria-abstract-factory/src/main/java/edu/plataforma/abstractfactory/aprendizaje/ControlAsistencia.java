package edu.plataforma.abstractfactory.aprendizaje;

/**
 * PRODUCTO ABSTRACTO C (caso de uso 2): mecanismo para registrar asistencia.
 */
public interface ControlAsistencia {

    /** @return modalidad de la familia ("PRESENCIAL" o "EN LÍNEA") */
    String obtenerModalidad();

    /**
     * @param estudiante nombre del estudiante
     * @return comprobante del registro de asistencia
     */
    String registrar(String estudiante);
}
