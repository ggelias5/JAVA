package Entorno_D.POOPROYECTO;

public class DesarrolladorJunior extends Empleado{ // HECHO DEL TODOO (ESO CREO)
    
    private DesarrolladorSenior tutorAsignado;
    private ProyectoSoftware proyectoAsignado;
    
    public DesarrolladorJunior(String idEmpleado, String nombre, double tarifaHora, boolean disponible, DesarrolladorSenior tutorAsignado) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.tutorAsignado = tutorAsignado;
        this.proyectoAsignado = null;
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return proyectosActuales == 0 && this.proyectoAsignado == null;
    }

    @Override
    public void mostrarFicha() {
        int numProyectos = (proyectoAsignado != null) ? 1 : 0; // UNO O NINGUN PROYECTO
        String estadoMax = (numProyectos == 1) ? " (MÁX)" : ""; // MAXIMO UN PROYECTO
        System.out.printf("  * [%s] %-15s (Dev Junior)      - %.1f€/h | Proyectos: %d%s%n", idEmpleado, nombre, tarifaHora, numProyectos, estadoMax);
    }

    //GETTERS Y SETTERS

    public DesarrolladorSenior getTutorAsignado(){
        return tutorAsignado;
    }
    public void setTutorAsignado(DesarrolladorSenior tutorAsignado){
        this.tutorAsignado = tutorAsignado;
    }
    public ProyectoSoftware getProyectoAsignado(){
        return proyectoAsignado;
    }
    public void setProyectoAsignado(ProyectoSoftware proyectoAsignado){
        this.proyectoAsignado = proyectoAsignado;
        this.disponible = (proyectoAsignado == null);
    }
}

