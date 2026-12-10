package vistas;

import Logica.Usuario;

/** Guarda al usuario que inicio sesion (lo necesitan las incidencias). */
public final class Sesion {

    private static Usuario usuarioActual;

    private Sesion() {
    }

    public static Usuario getUsuario() {
        return usuarioActual;
    }

    public static void iniciar(Usuario usuario) {
        usuarioActual = usuario;
    }

    public static void cerrar() {
        usuarioActual = null;
    }
}
