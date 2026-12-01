package edu.plataforma.abstractfactory.aprendizaje;

/**
 * PRODUCTO CONCRETO (familia PRESENCIAL): control de asistencia presencial en el campus.
 */
public class AsistenciaPorLista implements ControlAsistencia {

    @Override
    public String obtenerModalidad() {
        return "PRESENCIAL";
    }

    @Override
    public String registrar(String estudiante) {
        return "Asistencia de " + estudiante + " registrada en la lista impresa.";
    }
}
