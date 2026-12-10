package Logica;

public class Estudiante {

    private int idEstudiante;
    private int idCarrera;

    private String nombre;
    private String apellido;
    private String cedula;
    private String correoInstitucional;
    private boolean activo = true;

    public Estudiante() {
    }

    public Estudiante(int idEstudiante, int idCarrera, String nombre, String apellido, String cedula, String correoInstitucional) {
        this.idEstudiante = idEstudiante;
        this.idCarrera = idCarrera;
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.correoInstitucional = correoInstitucional;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public int getIdCarrera() {
        return idCarrera;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCedula() {
        return cedula;
    }

    public String getCorreoInstitucional() {
        return correoInstitucional;
    }

    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public void setIdCarrera(int idCarrera) {
        this.idCarrera = idCarrera;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public void setCorreoInstitucional(String correoInstitucional) {
        this.correoInstitucional = correoInstitucional;
    }

  
    public boolean isActivo() {
        return activo;
    }

   
    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    // Permite mostrar el nombre completo del estudiante
    @Override
    public String toString() {
        return nombre + " " + apellido;
    }

}
