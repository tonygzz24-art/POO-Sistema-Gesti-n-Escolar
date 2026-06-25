/**
 * Representa a un estudiante dentro del sistema escolar.
 * Esta clase utiliza encapsulamiento, ya que sus atributos son privados
 * y se accede a ellos mediante metodos publicos.
 */
public class Estudiante {
    private String matricula;
    private String nombre;
    private String carrera;
    private int semestre;

    /**
     * Constructor para inicializar un objeto Estudiante.
     */
    public Estudiante(String matricula, String nombre, String carrera, int semestre) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.carrera = carrera;
        this.semestre = semestre;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCarrera() {
        return carrera;
    }

    public int getSemestre() {
        return semestre;
    }

    /**
     * Muestra la informacion principal del estudiante.
     */
    public void mostrarInformacion() {
        System.out.println("Matricula: " + matricula);
        System.out.println("Nombre: " + nombre);
        System.out.println("Carrera: " + carrera);
        System.out.println("Semestre: " + semestre);
    }
}
