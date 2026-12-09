package Entorno_D.POOPROYECTO;

import java.util.ArrayList;

public class DesarrolladorSenior extends Empleado { // HECHO COMPLETO

    private double plusEspecialidad;
    private ArrayList<ProyectoSoftware> listaProyectos;

    public DesarrolladorSenior(String idEmpleado, String nombre, double tarifaHora, boolean disponible, double plusEspecialidad) { // CONSTRUCTOR
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.plusEspecialidad = plusEspecialidad;
        this.listaProyectos = new ArrayList<>();
    }

    @Override
    public double calcularCosteJornada(int horas) {
        return (this.tarifaHora + this.plusEspecialidad) * horas;
    }
    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) { return true;}

    @Override
    public void mostrarFicha() {
        System.out.printf("  * [%s] %-15s (Dev Senior)      - %.1f€/h | Proyectos: %d%n", idEmpleado, nombre, tarifaHora, listaProyectos.size());
    }

    // GETTERS Y SETTERS
    public double getPlusEspecialidad() { return plusEspecialidad; }
    public void setPlusEspecialidad(double plusEspecialidad) {
        this.plusEspecialidad = plusEspecialidad;
    }
    public ArrayList<ProyectoSoftware> getListaProyectos() { return listaProyectos;}
}