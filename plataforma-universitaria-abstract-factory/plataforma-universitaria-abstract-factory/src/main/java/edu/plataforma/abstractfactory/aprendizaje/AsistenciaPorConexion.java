package edu.plataforma.abstractfactory.aprendizaje;

/**
 * PRODUCTO CONCRETO (familia EN LÍNEA): control de asistencia en línea.
 */
public class AsistenciaPorConexion implements ControlAsistencia {

    @Override
    public String obtenerModalidad() {
        return "EN LÍNEA";
    }

    @Override
    public String registrar(String estudiante) {
        return "Asistencia de " + estudiante + " registrada por su conexión a la sesión.";
    }
}
