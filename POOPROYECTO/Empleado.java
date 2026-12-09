package Entorno_D.POOPROYECTO;

public abstract class Empleado { // HECHO TOTALMENTE

    protected String idEmpleado;
    protected String nombre;
    protected double tarifaHora;
    protected boolean disponible;
    protected double sueldoBase;

    public Empleado(String idEmpleado, String nombre, double tarifaHora, boolean disponible) {
        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.tarifaHora = tarifaHora;
        this.disponible = disponible;
    }

    public double calcularCosteJornada(int horas) { return this.tarifaHora * horas; }
    public abstract void mostrarFicha();
    public abstract boolean puedeAsignarseAProyecto(int proyectosActuales);

    //GETTERS Y SETTERS
    public String getIdEmpleado() { return idEmpleado; }
    public void setIdEmpleado(String idEmpleado) { this.idEmpleado = idEmpleado; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getTarifaHora() { return tarifaHora; }
    public void setTarifaHora(double tarifaHora) { this.tarifaHora = tarifaHora; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}


