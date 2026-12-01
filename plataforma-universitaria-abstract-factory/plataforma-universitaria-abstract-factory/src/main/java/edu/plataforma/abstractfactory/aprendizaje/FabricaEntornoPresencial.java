package edu.plataforma.abstractfactory.aprendizaje;

/**
 * FÁBRICA CONCRETA: produce la familia completa de herramientas del entorno PRESENCIAL
 * (AulaFisica, ExamenEnPapel y AsistenciaPorLista).
 */
public class FabricaEntornoPresencial implements FabricaEntornoAprendizaje {

    @Override
    public SalaDeClase crearSala() {
        return new AulaFisica();
    }

    @Override
    public Evaluacion crearEvaluacion() {
        return new ExamenEnPapel();
    }

    @Override
    public ControlAsistencia crearControlAsistencia() {
        return new AsistenciaPorLista();
    }
}
