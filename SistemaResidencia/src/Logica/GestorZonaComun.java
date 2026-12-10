package Logica;

import Dao.DAOZonaComun;
import Dao.DAOModulo;
import java.sql.SQLException;
import java.util.List;

public class GestorZonaComun {

    private DAOZonaComun daoZonaComun;
    private DAOModulo daoModulo;

    public GestorZonaComun(DAOZonaComun daoZonaComun,
            DAOModulo daoModulo) {

        this.daoZonaComun = daoZonaComun;
        this.daoModulo = daoModulo;
    }

    //Obtener un modulo y comprobar que exista
    private Modulo obtenerModulo(int idModulo) throws SQLException {

        if (idModulo <= 0) {
            throw new IllegalArgumentException(
                    "El id del módulo debe ser válido");
        }

        Modulo modulo = daoModulo.buscarPorId(idModulo);

        if (modulo == null) {
            throw new IllegalArgumentException(
                    "El modulo indicado no existe");
        }

        return modulo;
    }

    //Comprobar que el módulo este activo
    private Modulo obtenerModuloActivo(int idModulo)
            throws SQLException {

        Modulo modulo = obtenerModulo(idModulo);

        if (!modulo.isActivo()) {
            throw new IllegalArgumentException(
                    "No se puede utilizar un modulo desactivado");
        }

        return modulo;
    }

    //Validar el piso de acuerdo con los pisos del modulo
    private void validarPiso(int piso, Modulo modulo) {

        if (piso < 0 || piso >= modulo.getCantidadPisos()) {
            throw new IllegalArgumentException(
                    "El piso indicado no pertenece al modulo");
        }
    }

    //Validar los datos de una zona
    private void validarDatosZona(ZonaComun zona)
            throws SQLException {

        if (zona == null) {
            throw new IllegalArgumentException(
                    "La zona no puede ser nula");
        }

        if (zona.getNombreZona() == null
                || zona.getNombreZona().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "El nombre de la zona es obligatorio");
        }

        if (zona.getTipoZona() == null
                || zona.getTipoZona().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "El tipo de zona es obligatorio");
        }

        Modulo modulo = obtenerModuloActivo(zona.getIdModulo());

        validarPiso(zona.getPiso(), modulo);

        zona.setNombreZona(zona.getNombreZona().trim());
        zona.setTipoZona(zona.getTipoZona().trim());

        if (zona.getDescripcion() != null) {
            zona.setDescripcion(zona.getDescripcion().trim());
        }
    }

    //Registrar una zona nueva
    public int registrar(ZonaComun zona) throws SQLException {

        validarDatosZona(zona);

        return daoZonaComun.registrar(zona);
    }

    //Modificar los datos de una zona
    public boolean modificar(ZonaComun zona) throws SQLException {

        if (zona == null) {
            throw new IllegalArgumentException(
                    "La zona no puede ser nula");
        }

        if (zona.getIdZonaComun() <= 0) {
            throw new IllegalArgumentException(
                    "El id de la zona debe ser valido");
        }

        ZonaComun existente
                = daoZonaComun.buscarPorId(zona.getIdZonaComun());

        if (existente == null) {
            return false;
        }

        validarDatosZona(zona);

        return daoZonaComun.modificar(zona);
    }

    //Desactivar una zona
    public boolean desactivar(int idZonaComun) throws SQLException {

        if (idZonaComun <= 0) {
            throw new IllegalArgumentException(
                    "El id de la zona debe ser valido");
        }

        ZonaComun zona = daoZonaComun.buscarPorId(idZonaComun);

        if (zona == null || !zona.isActivo()) {
            return false;
        }

        return daoZonaComun.desactivar(idZonaComun);
    }

    //Reactivar una zona
    public boolean activar(int idZonaComun) throws SQLException {

        if (idZonaComun <= 0) {
            throw new IllegalArgumentException(
                    "El id de la zona debe ser valido");
        }

        ZonaComun zona = daoZonaComun.buscarPorId(idZonaComun);

        if (zona == null || zona.isActivo()) {
            return false;
        }

        Modulo modulo = obtenerModuloActivo(zona.getIdModulo());

        validarPiso(zona.getPiso(), modulo);

        return daoZonaComun.activar(idZonaComun);
    }

    //Buscar una zona por su id
    public ZonaComun buscarPorId(int idZonaComun)
            throws SQLException {

        if (idZonaComun <= 0) {
            throw new IllegalArgumentException(
                    "El id de la zona debe ser valido");
        }

        return daoZonaComun.buscarPorId(idZonaComun);
    }

    //Listar todas las zonas
    public List<ZonaComun> listar() throws SQLException {

        return daoZonaComun.listar();
    }

    //Listar las zonas de un modulo
    public List<ZonaComun> listarPorModulo(int idModulo)
            throws SQLException {

        obtenerModulo(idModulo);

        return daoZonaComun.listarPorModulo(idModulo);
    }
}
