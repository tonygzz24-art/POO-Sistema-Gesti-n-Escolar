public class EstudianteLicenciatura extends Estudiante {

    private String especialidad;

    public EstudianteLicenciatura(String matricula,
                                  String nombre,
                                  String carrera,
                                  int semestre,
                                  String especialidad) {

        super(matricula, nombre, carrera, semestre);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Especialidad: " + especialidad);
    }
    /**
     * Método exclusivo de la subclase EstudianteLicenciatura.
     */
    public void mostrarAreaEspecializacion() {
        System.out.println(
                "El estudiante se especializa en: " + especialidad
        );
    }
}

