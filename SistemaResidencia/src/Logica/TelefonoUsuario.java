package Logica;

public class TelefonoUsuario {

    private int idTelefonoUsuario;
    private String numero;
    private String tipoTelefono;
    private String esPrincipal;
    private int idUsuario;

    //Constructor para crear un telefono nuevo nuevo.
    public TelefonoUsuario(int idUsuario, String numero, String tipoTelefono, String esPrincipal) {
        this.idUsuario = idUsuario;
        this.numero = numero;
        this.tipoTelefono = tipoTelefono;
        this.esPrincipal = esPrincipal;
    }

    //Constructor para consultar un telefono existente
    public TelefonoUsuario(int idTelefonoUsuario, String numero, String tipoTelefono, String esPrincipal, int idUsuario) {
        this.idTelefonoUsuario = idTelefonoUsuario;
        this.numero = numero;
        this.tipoTelefono = tipoTelefono;
        this.esPrincipal = esPrincipal;
        this.idUsuario = idUsuario;
    }

    public int getIdTelefonoUsuario() {
        return idTelefonoUsuario;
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

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdTelefonoUsuario(int idTelefonoUsuario) {
        this.idTelefonoUsuario = idTelefonoUsuario;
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

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

}
