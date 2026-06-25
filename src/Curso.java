/**
 * Representa una materia o curso inscrito por el estudiante.
 */
public class Curso {
    private String clave;
    private String nombre;
    private int creditos;

    /**
     * Constructor de la clase Curso.
     */
    public Curso(String clave, String nombre, int creditos) {
        this.clave = clave;
        this.nombre = nombre;
        this.creditos = creditos;
    }

    public String getClave() {
        return clave;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public void mostrarInformacion() {
        System.out.println("Clave del curso: " + clave);
        System.out.println("Nombre del curso: " + nombre);
        System.out.println("Creditos: " + creditos);
    }
}
