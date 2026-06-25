import java.util.ArrayList;

/**
 * Administra una lista de evaluaciones.
 * Permite agregar evaluaciones, mostrarlas y buscar por matricula.
 */
public class GestorEvaluaciones {
    private ArrayList<Evaluacion> evaluaciones;

    /**
     * Constructor que inicializa la lista vacia de evaluaciones.
     */
    public GestorEvaluaciones() {
        evaluaciones = new ArrayList<>();
    }

    public void agregarEvaluacion(Evaluacion evaluacion) {
        evaluaciones.add(evaluacion);
    }

    public void mostrarEvaluaciones() {
        System.out.println("REPORTE GENERAL DE EVALUACIONES");
        for (Evaluacion evaluacion : evaluaciones) {
            evaluacion.mostrarResultado();
        }
    }

    public void buscarPorMatricula(String matricula) {
        boolean encontrado = false;
        System.out.println("\nBUSQUEDA POR MATRICULA: " + matricula);

        for (Evaluacion evaluacion : evaluaciones) {
            if (evaluacion.getEstudiante().getMatricula().equalsIgnoreCase(matricula)) {
                evaluacion.mostrarResultado();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron evaluaciones para esa matricula.");
        }
    }
}
