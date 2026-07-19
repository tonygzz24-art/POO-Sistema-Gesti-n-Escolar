/**
 * Clase principal del programa.
 * En esta clase se crean objetos de la clase base y de las clases derivadas
 * para comprobar el funcionamiento de la herencia.
 */
public class Main {

    public static void main(String[] args) {

        /*
         * Creación de un objeto de la clase base Estudiante.
         */
        Estudiante estudiante1 = new Estudiante(
                "A001",
                "Antonio Gonzalez",
                "Ingenieria en Sistemas",
                2
        );

        /*
         * Creación de un objeto de la subclase EstudianteLicenciatura.
         * Además de los datos heredados, incluye una especialidad.
         */
        EstudianteLicenciatura estudiante2 =
                new EstudianteLicenciatura(
                        "A002",
                        "Maria Lopez",
                        "Ingenieria Industrial",
                        3,
                        "Calidad y Produccion"
                );

        /*
         * Creación de un objeto de la subclase EstudiantePosgrado.
         * Además de los datos heredados, incluye un programa
         * y una línea de investigación.
         */
        EstudiantePosgrado estudiante3 =
                new EstudiantePosgrado(
                        "A003",
                        "Carlos Perez",
                        "Administracion",
                        1,
                        "Maestria en Administracion",
                        "Innovacion y gestion empresarial"
                );

        /*
         * Creación de los cursos.
         */
        Curso curso1 = new Curso(
                "POO101",
                "Programacion Orientada a Objetos",
                6
        );

        Curso curso2 = new Curso(
                "BDR102",
                "Bases de Datos Relacionales",
                5
        );

        /*
         * Creación de evaluaciones.
         *
         * Aunque estudiante2 y estudiante3 pertenecen a clases derivadas,
         * pueden utilizarse como objetos Estudiante debido a la herencia.
         */
        Evaluacion evaluacion1 = new Evaluacion(
                estudiante1,
                curso1,
                90,
                88,
                95
        );

        Evaluacion evaluacion2 = new Evaluacion(
                estudiante2,
                curso1,
                75,
                80,
                78
        );

        Evaluacion evaluacion3 = new Evaluacion(
                estudiante3,
                curso2,
                60,
                68,
                70
        );

        /*
         * Uso del gestor para administrar las evaluaciones.
         */
        GestorEvaluaciones gestor = new GestorEvaluaciones();

        gestor.agregarEvaluacion(evaluacion1);
        gestor.agregarEvaluacion(evaluacion2);
        gestor.agregarEvaluacion(evaluacion3);

        /*
         * Ejecución de los métodos del sistema anterior.
         */
        gestor.mostrarEvaluaciones();
        gestor.buscarPorMatricula("A001");

        /*
         * Demostración de la herencia y la sobrescritura.
         */
        System.out.println(
                "\nDEMOSTRACION DE HERENCIA"
        );

        System.out.println(
                "--------------------------------------------"
        );

        System.out.println(
                "\nINFORMACION DEL ESTUDIANTE DE LICENCIATURA"
        );

        estudiante2.mostrarInformacion();

        System.out.println("\nMETODO EXCLUSIVO DE ESTUDIANTE LICENCIATURA");

        estudiante2.mostrarAreaEspecializacion();

        System.out.println(
                "\nINFORMACION DEL ESTUDIANTE DE POSGRADO"
        );

        estudiante3.mostrarInformacion();

        /*
         * Ejecución del método exclusivo de EstudiantePosgrado.
         */
        System.out.println(
                "\nMETODO EXCLUSIVO DE LA SUBCLASE"
        );

        estudiante3.mostrarProyectoInvestigacion();

        /*
         * Demostración sencilla de polimorfismo.
         *
         * Las variables son de tipo Estudiante, pero contienen
         * objetos de las clases derivadas.
         */
        System.out.println(
                "\nDEMOSTRACION DE POLIMORFISMO"
        );

        Estudiante[] estudiantes = {
                estudiante1,
                estudiante2,
                estudiante3
        };

        for (Estudiante estudiante : estudiantes) {
            System.out.println(
                    "--------------------------------------------"
            );

            estudiante.mostrarInformacion();
        }
    }
}
