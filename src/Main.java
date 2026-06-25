/**
 * Clase principal del programa.
 * En esta clase se instancian objetos y se ejecutan los metodos
 * que forman parte de la aplicacion simple en linea.
 */
public class Main {
    public static void main(String[] args) {
        // Creacion de objetos de tipo Estudiante
        Estudiante estudiante1 = new Estudiante("A001", "Antonio Gonzalez", "Ingenieria en Sistemas", 2);
        Estudiante estudiante2 = new Estudiante("A002", "Maria Lopez", "Ingenieria Industrial", 3);
        Estudiante estudiante3 = new Estudiante("A003", "Carlos Perez", "Administracion", 1);

        // Creacion de objetos de tipo Curso
        Curso curso1 = new Curso("POO101", "Programacion Orientada a Objetos", 6);
        Curso curso2 = new Curso("BDR102", "Bases de Datos Relacionales", 5);

        // Creacion de evaluaciones relacionando estudiantes con cursos
        Evaluacion evaluacion1 = new Evaluacion(estudiante1, curso1, 90, 88, 95);
        Evaluacion evaluacion2 = new Evaluacion(estudiante2, curso1, 75, 80, 78);
        Evaluacion evaluacion3 = new Evaluacion(estudiante3, curso2, 60, 68, 70);

        // Uso de una clase gestora para administrar las evaluaciones
        GestorEvaluaciones gestor = new GestorEvaluaciones();
        gestor.agregarEvaluacion(evaluacion1);
        gestor.agregarEvaluacion(evaluacion2);
        gestor.agregarEvaluacion(evaluacion3);

        // Ejecucion de metodos del sistema
        gestor.mostrarEvaluaciones();
        gestor.buscarPorMatricula("A001");
    }
}
