package Logica;

import Dao.DAOHabitacion;
import Dao.DAOModulo;

import java.sql.SQLException;
import java.util.List;

public class GestorHabitacion {

    //Dependencias de las interfaces DAO
    private final DAOHabitacion daoHabitacion;
    private final DAOModulo daoModulo;

    //Constructor que recibe los DAO mediante inyeccion de dependencia
    public GestorHabitacion(DAOHabitacion daoHabitacion,
            DAOModulo daoModulo) {

        if (daoHabitacion == null || daoModulo == null) {
            throw new IllegalArgumentException("Los DAO no pueden ser nulos");
        }

        this.daoHabitacion = daoHabitacion;
        this.daoModulo = daoModulo;
    }

    //Comprueba que el modulo exista
    private Modulo obtenerModulo(int idModulo) throws SQLException {

        if (idModulo <= 0) {
            throw new IllegalArgumentException("El id del modulo no es valido");
        }

        Modulo modulo = daoModulo.buscarPorId(idModulo);

        if (modulo == null) {
            throw new IllegalArgumentException("El modulo seleccionado no existe.");
        }

        return modulo;
    }

    //Comprueba que el modulo se encuentre activo
    private void validarModuloActivo(Modulo modulo) {

        if (!modulo.isActivo()) {
            throw new IllegalArgumentException(
                    "No se pueden administrar habitaciones en un modulo inactivo"
            );
        }
    }

    //Comprueba que el piso pertenezca al rango del modulo
    private void validarPiso(int piso, Modulo modulo) {

        if (piso < 0 || piso >= modulo.getCantidadPisos()) {
            throw new IllegalArgumentException(
                    "El piso debe estar entre 0 y "
                    + (modulo.getCantidadPisos() - 1) + "."
            );
        }
    }

    //Valida los datos generales de una habitacion
    private void validarDatosHabitacion(Habitacion habitacion)
            throws SQLException {

        if (habitacion == null) {
            throw new IllegalArgumentException("La habitacion no puede ser nula");
        }

        if (habitacion.getLetraHabitacion() == null
                || habitacion.getLetraHabitacion().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "La letra de la habitacion es obligatoria"
            );
        }

        if (habitacion.getLetraHabitacion().trim().length() > 10) {
            throw new IllegalArgumentException(
                    "La letra de la habitacion no puede superar los 10 caracteres"
            );
        }

        if (habitacion.getCapacidad() <= 0) {
            throw new IllegalArgumentException(
                    "La capacidad debe ser mayor que cero"
            );
        }

        //Comprueba que el modulo exista
        Modulo modulo = obtenerModulo(habitacion.getIdModulo());

        //Comprueba que el modulo este activo
        validarModuloActivo(modulo);

        //Comprueba que el piso pertenezca al modulo
        validarPiso(habitacion.getPiso(), modulo);
    }

    //Registra una habitacion nueva
    public int registrar(Habitacion habitacion) throws SQLException {

        validarDatosHabitacion(habitacion);

        String letra = habitacion.getLetraHabitacion().trim();

        //Comprueba que la ubicacion no este ocupada
        Habitacion existente = daoHabitacion.buscarPorUbicacion(
                habitacion.getIdModulo(),
                habitacion.getPiso(),
                letra
        );

        if (existente != null) {
            throw new IllegalArgumentException(
                    "Ya existe una habitacion registrada en esa ubicacion"
            );
        }

        habitacion.setLetraHabitacion(letra);

        return daoHabitacion.registrar(habitacion);
    }

    //Modifica los datos de una habitacion existente
    public boolean modificar(Habitacion habitacion) throws SQLException {

        if (habitacion == null) {
            throw new IllegalArgumentException("La habitacion no puede ser nula");
        }

        if (habitacion.getIdHabitacion() <= 0) {
            throw new IllegalArgumentException(
                    "El ID de la habitacion no es valido"
            );
        }

        validarDatosHabitacion(habitacion);

        //Comprueba que la habitacion exista
        Habitacion existente = daoHabitacion.buscarPorId(
                habitacion.getIdHabitacion()
        );

        if (existente == null) {
            return false;
        }

        String letra = habitacion.getLetraHabitacion().trim();

        //Comprueba si otra habitacion ocupa esa ubicacion
        Habitacion ubicada = daoHabitacion.buscarPorUbicacion(
                habitacion.getIdModulo(),
                habitacion.getPiso(),
                letra
        );

        if (ubicada != null
                && ubicada.getIdHabitacion() != habitacion.getIdHabitacion()) {

            throw new IllegalArgumentException(
                    "Otra habitacion ya ocupa esa ubicacion"
            );
        }

        habitacion.setLetraHabitacion(letra);

        return daoHabitacion.modificar(habitacion);
    }

    //Desactiva una habitacion
    public boolean desactivar(int idHabitacion) throws SQLException {

        if (idHabitacion <= 0) {
            throw new IllegalArgumentException(
                    "El ID de la habitacion no es valido"
            );
        }

        return daoHabitacion.desactivar(idHabitacion);
    }

    //Activa nuevamente una habitacion
    public boolean activar(int idHabitacion) throws SQLException {

        if (idHabitacion <= 0) {
            throw new IllegalArgumentException(
                    "El id de la habitacion no es valido"
            );
        }

        //Comprueba que la habitacion exista
        Habitacion habitacion = daoHabitacion.buscarPorId(idHabitacion);

        if (habitacion == null) {
            return false;
        }

        //Comprueba que el modulo propietario exista y este activo
        Modulo modulo = obtenerModulo(habitacion.getIdModulo());

        validarModuloActivo(modulo);

        //Comprueba que el piso siga perteneciendo al modulo
        validarPiso(habitacion.getPiso(), modulo);

        return daoHabitacion.activar(idHabitacion);
    }

    //Busca una habitacion mediante su id
    public Habitacion buscarPorId(int idHabitacion) throws SQLException {

        if (idHabitacion <= 0) {
            throw new IllegalArgumentException(
                    "El ID de la habitacion no es valido."
            );
        }

        return daoHabitacion.buscarPorId(idHabitacion);
    }

    //Busca una habitacion mediante su ubicacion
    public Habitacion buscarPorUbicacion(int idModulo, int piso,
            String letraHabitacion) throws SQLException {

        Modulo modulo = obtenerModulo(idModulo);

        validarPiso(piso, modulo);

        if (letraHabitacion == null
                || letraHabitacion.trim().isEmpty()
                || letraHabitacion.trim().length() > 10) {

            throw new IllegalArgumentException(
                    "La letra de la habitacion no es valida"
            );
        }

        return daoHabitacion.buscarPorUbicacion(
                idModulo,
                piso,
                letraHabitacion.trim()
        );
    }

    //Obtiene todas las habitaciones registradas
    public List<Habitacion> listar() throws SQLException {

        return daoHabitacion.listar();
    }

    //Obtiene las habitaciones pertenecientes a un modulo
    public List<Habitacion> listarPorModulo(int idModulo) throws SQLException {

        obtenerModulo(idModulo);

        return daoHabitacion.listarPorModulo(idModulo);
    }
}
