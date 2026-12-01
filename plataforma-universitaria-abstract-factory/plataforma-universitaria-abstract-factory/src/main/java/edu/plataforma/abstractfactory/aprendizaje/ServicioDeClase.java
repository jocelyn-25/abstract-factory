package edu.plataforma.abstractfactory.aprendizaje;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * CLIENTE del caso de uso 2.
 *
 * Organiza una sesión de clase usando únicamente las interfaces de producto.
 * No sabe si la clase es presencial o en línea: eso lo decide la fábrica recibida.
 */
public class ServicioDeClase {

    private final SalaDeClase sala;
    private final Evaluacion evaluacion;
    private final ControlAsistencia asistencia;

    /**
     * @param fabrica fábrica de la modalidad deseada
     * @throws NullPointerException  si la fábrica es nula
     * @throws IllegalStateException si los productos no son de la misma modalidad
     */
    public ServicioDeClase(FabricaEntornoAprendizaje fabrica) {
        Objects.requireNonNull(fabrica, "La fábrica del entorno no puede ser nula.");
        this.sala = fabrica.crearSala();
        this.evaluacion = fabrica.crearEvaluacion();
        this.asistencia = fabrica.crearControlAsistencia();

        // Protección de la familia: si alguien arma una fábrica que mezcla modalidades, se rechaza.
        String modalidad = sala.obtenerModalidad();
        if (!modalidad.equals(evaluacion.obtenerModalidad()) || !modalidad.equals(asistencia.obtenerModalidad())) {
            throw new IllegalStateException("La fábrica mezcló herramientas de modalidades distintas.");
        }
    }

    /** @return modalidad del servicio (la de su familia de productos) */
    public String obtenerModalidad() {
        return sala.obtenerModalidad();
    }

    /**
     * Imparte la clase: inicia la sala, registra la asistencia y aplica la evaluación.
     *
     * @param materia     materia que se imparte (no vacía)
     * @param estudiantes estudiantes asistentes (al menos uno)
     * @return líneas del registro de la sesión, en orden
     * @throws IllegalArgumentException si la materia está vacía o no hay estudiantes
     */
    public List<String> impartirClase(String materia, List<String> estudiantes) {
        if (materia == null || materia.isBlank()) {
            throw new IllegalArgumentException("La materia es obligatoria.");
        }
        if (estudiantes == null || estudiantes.isEmpty()) {
            throw new IllegalArgumentException("Debe haber al menos un estudiante.");
        }
        List<String> registro = new ArrayList<>();
        registro.add(sala.iniciarClase(materia));
        for (String estudiante : estudiantes) {
            registro.add(asistencia.registrar(estudiante));
        }
        registro.add(evaluacion.aplicar(materia) + " (" + evaluacion.obtenerDuracionMinutos() + " min)");
        return registro;
    }
}
