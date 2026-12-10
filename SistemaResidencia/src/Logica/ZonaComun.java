package Logica;

//Esta tabla representa la zonas Banos,concinas, areas compartidas y espacios de uso comun.
public class ZonaComun {

    private int idZonaComun;
    private int idModulo;
    private String nombreZona;
    private String tipoZona;
    private int piso;
    private String descripcion;
    private boolean activo = true;

    // Constructor para registrar una zona nueva.
    public ZonaComun(int idModulo, String nombreZona, String tipoZona, int piso, String descripcion) {

        this.idModulo = idModulo;
        this.nombreZona = nombreZona;
        this.tipoZona = tipoZona;
        this.piso = piso;
        this.descripcion = descripcion;
    }

    // Constructor para representar una zona existente.
    public ZonaComun(int idZonaComun, int idModulo,
            String nombreZona, String tipoZona, int piso, String descripcion) {

        this.idZonaComun = idZonaComun;
        this.idModulo = idModulo;
        this.nombreZona = nombreZona;
        this.tipoZona = tipoZona;
        this.piso = piso;
        this.descripcion = descripcion;
    }

    public int getIdZonaComun() {
        return idZonaComun;
    }

    public int getIdModulo() {
        return idModulo;
    }

    public String getNombreZona() {
        return nombreZona;
    }

    public String getTipoZona() {
        return tipoZona;
    }

    public int getPiso() {
        return piso;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setIdZonaComun(int idZonaComun) {
        this.idZonaComun = idZonaComun;
    }

    public void setIdModulo(int idModulo) {
        this.idModulo = idModulo;
    }

    public void setNombreZona(String nombreZona) {
        this.nombreZona = nombreZona;
    }

    public void setTipoZona(String tipoZona) {
        this.tipoZona = tipoZona;
    }

    public void setPiso(int piso) {
        this.piso = piso;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return nombreZona + " - Piso " + piso;
    }

}
