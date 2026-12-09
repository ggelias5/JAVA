package Entorno_D.POOPROYECTO;

import java.util.ArrayList;

public class ProjectManager extends Empleado { // HECHO (MAS O MENOS NO LO SE XD)

    private double plusGestion;
    private ArrayList<ProyectoSoftware> listaProyectosLiderados;

       public ProjectManager(String idEmpleado, String nombre, double tarifaHora, boolean disponible, double plusGestion) { // CONSTRUCTOR
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.plusGestion = plusGestion;
        this.listaProyectosLiderados = new ArrayList<>();
    }

    @Override public void mostrarFicha() { 
        System.out.println("Proyect Manager: " + nombre + "ID: " + idEmpleado); 
        return;
    }
    public void aprobarPresupuesto() {
        System.out.println("Se ha aprobado el presupuesto para el proyecto.");
        return;
    }
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {return false; }
    public void evaluarRiesgoProyecto() {
        System.out.println("El Project Manager " + nombre + " está evaluando los riesgos del proyecto.");
        return;
    }

    //GETTER Y SETTER
    public double getPlusGestion() {return plusGestion; }
    public void setPlusGestion(double plusGestion) {
        this.plusGestion = plusGestion; 
    }
    public ArrayList<ProyectoSoftware> getListaProyectosLiderados(){
    return this.listaProyectosLiderados;
    }

}
