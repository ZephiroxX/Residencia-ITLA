package Logica;

import java.time.LocalDate;

public class Usuario {

    private int idUsuario;
    private String nombres;
    private String apellidos;
    private String correo;
    private String contrasenaHash;
    private LocalDate fechaCreacion;
    private int idRol;
    private boolean activo = true;

// Constructor para registrar un usuario nuevo.
    public Usuario(int idUsuario, String nombres, String apellidos, String correo, int idRol) {
        this.idUsuario = idUsuario;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correo = correo;
        this.idRol = idRol;
    }

    //Permite recuperar un usuario sin incluir el hash de la contrasena
    public Usuario(int idUsuario, String nombres, String apellidos, String correo, LocalDate fechaCreacion, int idRol) {
        this.idUsuario = idUsuario;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correo = correo;
        this.fechaCreacion = fechaCreacion;
        this.idRol = idRol;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getCorreo() {
        return correo;
    }

    public String getContrasenaHash() {
        return contrasenaHash;
    }

    public int getIdRol() {
        return idRol;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public void setContrasenaHash(String contrasenaHash) {
        this.contrasenaHash = contrasenaHash;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

}
