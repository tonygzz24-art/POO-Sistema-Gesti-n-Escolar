/**
 * Representa la evaluacion de un estudiante en un curso.
 * Relaciona objetos de tipo Estudiante y Curso.
 */
public class Evaluacion {
    private Estudiante estudiante;
    private Curso curso;
    private double calificacion1;
    private double calificacion2;
    private double calificacion3;

    /**
     * Constructor para crear una evaluacion con tres calificaciones.
     */
    public Evaluacion(Estudiante estudiante, Curso curso, double calificacion1, double calificacion2, double calificacion3) {
        this.estudiante = estudiante;
        this.curso = curso;
        this.calificacion1 = calificacion1;
        this.calificacion2 = calificacion2;
        this.calificacion3 = calificacion3;
    }

    /**
     * Calcula el promedio de las tres calificaciones.
     */
    public double calcularPromedio() {
        return (calificacion1 + calificacion2 + calificacion3) / 3;
    }

    /**
     * Determina si el estudiante aprueba. Se considera aprobado con 70 o mas.
     */
    public boolean estaAprobado() {
        return calcularPromedio() >= 70;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Curso getCurso() {
        return curso;
    }

    /**
     * Imprime el resultado de la evaluacion de forma ordenada.
     */
    public void mostrarResultado() {
        System.out.println("--------------------------------------------");
        System.out.println("Estudiante: " + estudiante.getNombre());
        System.out.println("Matricula: " + estudiante.getMatricula());
        System.out.println("Curso: " + curso.getNombre());
        System.out.printf("Promedio: %.2f%n", calcularPromedio());
        System.out.println("Estado: " + (estaAprobado() ? "Aprobado" : "Reprobado"));
    }
}
