package Logica;

public class Habitacion {

    private int idHabitacion;
    private String letraHabitacion;
    private int piso;
    private int capacidad;
    private int idModulo;
    private boolean activo = true;

    //Constructor para registrar una habitacion nueva
    public Habitacion(int idModulo, String letraHabitacion,
            int piso, int capacidad) {

        this.idModulo = idModulo;
        this.letraHabitacion = letraHabitacion;
        this.piso = piso;
        this.capacidad = capacidad;
    }

    //Constructor para representar una habitacion existente
    public Habitacion(int idHabitacion, int idModulo,
            String letraHabitacion, int piso, int capacidad) {

        this.idHabitacion = idHabitacion;
        this.idModulo = idModulo;
        this.letraHabitacion = letraHabitacion;
        this.piso = piso;
        this.capacidad = capacidad;
    }

    public int getIdHabitacion() {
        return idHabitacion;
    }

    public int getIdModulo() {
        return idModulo;
    }

    public String getLetraHabitacion() {
        return letraHabitacion;
    }

    public int getPiso() {
        return piso;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setIdHabitacion(int idHabitacion) {
        this.idHabitacion = idHabitacion;
    }

    public void setIdModulo(int idModulo) {
        this.idModulo = idModulo;
    }

    public void setLetraHabitacion(String letraHabitacion) {
        this.letraHabitacion = letraHabitacion;
    }

    public void setPiso(int piso) {
        this.piso = piso;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "Habitacion " + letraHabitacion + " - Piso " + piso;
    }
}
