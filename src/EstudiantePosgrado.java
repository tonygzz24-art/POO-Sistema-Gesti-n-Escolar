/**
 * Clase derivada de Estudiante.
 * Representa a un estudiante de posgrado.
 */
public class EstudiantePosgrado extends Estudiante {

    private String programa;
    private String lineaInvestigacion;

    /**
     * Constructor de la clase EstudiantePosgrado.
     * Reutiliza el constructor de Estudiante mediante super().
     */
    public EstudiantePosgrado(String matricula,
                              String nombre,
                              String carrera,
                              int semestre,
                              String programa,
                              String lineaInvestigacion) {

        super(matricula, nombre, carrera, semestre);
        this.programa = programa;
        this.lineaInvestigacion = lineaInvestigacion;
    }

    public String getPrograma() {
        return programa;
    }

    public String getLineaInvestigacion() {
        return lineaInvestigacion;
    }

    /**
     * Sobrescribe el método de la clase base y agrega
     * información específica del estudiante de posgrado.
     */
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Programa de posgrado: " + programa);
        System.out.println("Línea de investigación: " + lineaInvestigacion);
    }

    /**
     * Método exclusivo de la subclase EstudiantePosgrado.
     */
    public void mostrarProyectoInvestigacion() {
        System.out.println(
                "El estudiante desarrolla una investigación en: "
                        + lineaInvestigacion
        );
    }
}