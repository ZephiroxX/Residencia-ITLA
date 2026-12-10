
package Logica;


public class TelefonoEstudiante {
    private int idTelefonoEstudiante;
    private int idEstudiante;
    private String numero;
    private String tipoTelefono;
    private String esPrincipal;

    public TelefonoEstudiante(int idTelefonoEstudiante, int idEstudiante, String numero, String tipoTelefono, String esPrincipal) {
        this.idTelefonoEstudiante = idTelefonoEstudiante;
        this.idEstudiante = idEstudiante;
        this.numero = numero;
        this.tipoTelefono = tipoTelefono;
        this.esPrincipal = esPrincipal;
    }

    public int getIdTelefonoEstudiante() {
        return idTelefonoEstudiante;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public String getNumero() {
        return numero;
    }

    public String getTipoTelefono() {
        return tipoTelefono;
    }

    public String getEsPrincipal() {
        return esPrincipal;
    }

    public void setIdTelefonoEstudiante(int idTelefonoEstudiante) {
        this.idTelefonoEstudiante = idTelefonoEstudiante;
    }

    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void setTipoTelefono(String tipoTelefono) {
        this.tipoTelefono = tipoTelefono;
    }

    public void setEsPrincipal(String esPrincipal) {
        this.esPrincipal = esPrincipal;
    }
    
    

}
