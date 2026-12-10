package Logica;

import Dao.DAOEstudiante;
import Dao.DAOCarrera;

import java.sql.SQLException;
import java.util.List;

public class GestorEstudiante {

//Dependencias de las interfaces DAO
    private final DAOEstudiante daoEstudiante;
    private final DAOCarrera daoCarrera;

    //Constructor que recibe los DAO mediante inyeccion de dependencia
    public GestorEstudiante(DAOEstudiante daoEstudiante,
            DAOCarrera daoCarrera) {

        if (daoEstudiante == null || daoCarrera == null) {
            throw new IllegalArgumentException("Los DAO no pueden ser nulos.");
        }

        this.daoEstudiante = daoEstudiante;
        this.daoCarrera = daoCarrera;
    }

    //Valida los datos generales de un estudiante
    private void validarDatosEstudiante(Estudiante estudiante)
            throws SQLException {

        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante no puede ser nulo.");
        }

        if (estudiante.getIdEstudiante() <= 0) {
            throw new IllegalArgumentException("El ID del estudiante no es valido.");
        }

        if (estudiante.getNombre() == null
                || estudiante.getNombre().trim().isEmpty()) {

            throw new IllegalArgumentException("El nombre es obligatorio.");
        }

        if (estudiante.getApellido() == null
                || estudiante.getApellido().trim().isEmpty()) {

            throw new IllegalArgumentException("El apellido es obligatorio.");
        }

        if (estudiante.getCedula() == null
                || !estudiante.getCedula().trim().matches("\\d{11}")) {

            throw new IllegalArgumentException(
                    "La cedula debe contener exactamente 11 digitos."
            );
        }

        if (estudiante.getCorreoInstitucional() == null
                || !estudiante.getCorreoInstitucional().trim()
                        .matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            throw new IllegalArgumentException(
                    "El correo institucional no tiene un formato valido."
            );
        }

        if (estudiante.getIdCarrera() <= 0) {
            throw new IllegalArgumentException("Debe seleccionar una carrera valida.");
        }

        //Comprueba que la carrera seleccionada exista
        if (daoCarrera.buscarPorId(estudiante.getIdCarrera()) == null) {
            throw new IllegalArgumentException("La carrera seleccionada no existe.");
        }
    }

    //Registra un estudiante nuevo
    public boolean registrar(Estudiante estudiante) throws SQLException {

        validarDatosEstudiante(estudiante);

        if (daoEstudiante.buscarPorId(estudiante.getIdEstudiante()) != null) {
            throw new IllegalArgumentException("El ID del estudiante ya existe.");
        }

        String cedula = estudiante.getCedula().trim();

        if (daoEstudiante.buscarPorCedula(cedula) != null) {
            throw new IllegalArgumentException("Ya existe un estudiante con esa cedula.");
        }

        estudiante.setNombre(estudiante.getNombre().trim());
        estudiante.setApellido(estudiante.getApellido().trim());
        estudiante.setCedula(cedula);
        estudiante.setCorreoInstitucional(
                estudiante.getCorreoInstitucional().trim()
        );

        return daoEstudiante.registrar(estudiante);
    }

    //Modifica los datos de un estudiante existente
    public boolean modificar(Estudiante estudiante) throws SQLException {

        validarDatosEstudiante(estudiante);

        Estudiante existente
                = daoEstudiante.buscarPorId(estudiante.getIdEstudiante());

        if (existente == null) {
            return false;
        }

        String cedula = estudiante.getCedula().trim();

        Estudiante estudianteConCedula
                = daoEstudiante.buscarPorCedula(cedula);

        if (estudianteConCedula != null
                && estudianteConCedula.getIdEstudiante()
                != estudiante.getIdEstudiante()) {

            throw new IllegalArgumentException(
                    "Esa cedula pertenece a otro estudiante."
            );
        }

        estudiante.setNombre(estudiante.getNombre().trim());
        estudiante.setApellido(estudiante.getApellido().trim());
        estudiante.setCedula(cedula);
        estudiante.setCorreoInstitucional(
                estudiante.getCorreoInstitucional().trim()
        );

        return daoEstudiante.modificar(estudiante);
    }

    //Desactiva un estudiante
    public boolean desactivar(int idEstudiante) throws SQLException {

        if (idEstudiante <= 0) {
            throw new IllegalArgumentException("El ID del estudiante no es valido.");
        }

        return daoEstudiante.desactivar(idEstudiante);
    }

    //Activa nuevamente un estudiante
    public boolean activar(int idEstudiante) throws SQLException {

        if (idEstudiante <= 0) {
            throw new IllegalArgumentException("El ID del estudiante no es valido.");
        }

        return daoEstudiante.activar(idEstudiante);
    }

    //Busca un estudiante mediante su identificador
    public Estudiante buscarPorId(int idEstudiante) throws SQLException {

        if (idEstudiante <= 0) {
            throw new IllegalArgumentException("El ID del estudiante no es valido.");
        }

        return daoEstudiante.buscarPorId(idEstudiante);
    }

    //Busca un estudiante mediante su cedula
    public Estudiante buscarPorCedula(String cedula) throws SQLException {

        if (cedula == null || !cedula.trim().matches("\\d{11}")) {
            throw new IllegalArgumentException("La cedula debe contener 11 digitos.");
        }

        return daoEstudiante.buscarPorCedula(cedula.trim());
    }

    //Obtiene todos los estudiantes registrados
    public List<Estudiante> listar() throws SQLException {

        return daoEstudiante.listar();
    }

    //Obtiene los estudiantes pertenecientes a una carrera
    public List<Estudiante> listarPorCarrera(int idCarrera) throws SQLException {

        if (idCarrera <= 0) {
            throw new IllegalArgumentException("El ID de la carrera no es valido.");
        }

        if (daoCarrera.buscarPorId(idCarrera) == null) {
            throw new IllegalArgumentException("La carrera seleccionada no existe.");
        }

        return daoEstudiante.listarPorCarrera(idCarrera);
    }
}
