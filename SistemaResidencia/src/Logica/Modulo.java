package Logica;

public class Modulo {

    private int idModulo;
    private int cantidadPisos;
    private String generoPermitido;
    private boolean activo = true;

    // Constructor para registrar un modulo nuevo.
    public Modulo(int cantidadPisos, String generoPermitido) {
        this.cantidadPisos = cantidadPisos;
        this.generoPermitido = generoPermitido;
    }

    // Constructor para representar un modulo existente.
    public Modulo(int idModulo, int cantidadPisos, String generoPermitido) {
        this.idModulo = idModulo;
        this.cantidadPisos = cantidadPisos;
        this.generoPermitido = generoPermitido;
    }

    public int getIdModulo() {
        return idModulo;
    }

    public int getCantidadPisos() {
        return cantidadPisos;
    }

    public String getGeneroPermitido() {
        return generoPermitido;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setIdModulo(int idModulo) {
        this.idModulo = idModulo;
    }

    public void setCantidadPisos(int cantidadPisos) {
        this.cantidadPisos = cantidadPisos;
    }

    public void setGeneroPermitido(String generoPermitido) {
        this.generoPermitido = generoPermitido;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "Modulo " + idModulo + " - " + generoPermitido;
    }
}
