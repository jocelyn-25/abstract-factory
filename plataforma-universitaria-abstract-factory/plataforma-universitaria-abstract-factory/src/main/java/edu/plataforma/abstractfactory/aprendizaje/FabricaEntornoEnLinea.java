package edu.plataforma.abstractfactory.aprendizaje;

/**
 * FÁBRICA CONCRETA: produce la familia completa de herramientas del entorno EN LÍNEA
 * (AulaVirtual, ExamenEnLinea y AsistenciaPorConexion).
 */
public class FabricaEntornoEnLinea implements FabricaEntornoAprendizaje {

    @Override
    public SalaDeClase crearSala() {
        return new AulaVirtual();
    }

    @Override
    public Evaluacion crearEvaluacion() {
        return new ExamenEnLinea();
    }

    @Override
    public ControlAsistencia crearControlAsistencia() {
        return new AsistenciaPorConexion();
    }
}
