package Logica;

public class Carrera {

    private int idCarrera;
    private String nombreCarrera;
    
    
    //Constructor para representar una carrera
    public Carrera(int idCarrera, String nombreCarrera) {
        this.idCarrera = idCarrera;
        this.nombreCarrera = nombreCarrera;
    }

    public int getIdCarrera() {
        return idCarrera;
    }

    public String getNombreCarrera() {
        return nombreCarrera;
    }

    public void setIdCarrera(int idCarrera) {
        this.idCarrera = idCarrera;
    }

    public void setNombreCarrera(String nombreCarrera) {
        this.nombreCarrera = nombreCarrera;
    }

    // Permite mostrar el nombre de la carrera en un JComboBox.
    @Override
    public String toString() {
        return nombreCarrera;
    }
    

}
