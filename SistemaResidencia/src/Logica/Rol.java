
package Logica;


public class Rol {
    
    private int  idRol;
    private String nombre;
    
    
    //Constructor para registrar o representar un rol nuevo cuando no tenemos su id
    public Rol(String nombre) {
        this.nombre = nombre;
    }

    
    //Constructor para recuperar un registro existente en la base de datos.
    public Rol(int idRol, String nombre) {
        this.idRol = idRol;
        this.nombre = nombre;
    }

    public int getIdRol() {
        return idRol;
    }

    public String getNombre() {
        return nombre;
    }

    public void setIdRol(int idRol) {
        this.idRol = idRol;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    
    //Este to string permite que se pueda mostrar el nombre del rol
    //en la parte grafica.
    
    
    @Override
    public String toString() {
        return nombre;
    }
    

    
    
}
