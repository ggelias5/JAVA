package Entorno_D.POOPROYECTO;

public class Tarea { // HECHO (ESO CREO YO)

    private String codigo;
    private String descripcion;
    private int horasEstimadas;
    private int horasReales;
    private EstadoTarea estado;
    private Empleado empleadoAsignado;

    public Tarea(String codigo, String descripcion, int horasEstimadas) { //CONSTRUCTOR
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.horasEstimadas = horasEstimadas;
        this.horasReales = 0;
        this.estado = EstadoTarea.PENDIENTE;
        this.empleadoAsignado = null;
    }

    public void imputarHoras(int horas) { // DIFERENCIA HORAS REALES DE NEGATIVAS (NO VALIDAS)
        if (horas > 0) {
            this.horasReales += horas;
            if (this.estado == EstadoTarea.PENDIENTE) {
                this.estado = EstadoTarea.EN_PROCESO; }
        }
    }
    public void asignarEmpleado(Empleado emp) {
        this.empleadoAsignado = emp;
    }
    public double calcularCosteTarea() {
        if (this.empleadoAsignado == null) { return 0.0; }
        return this.empleadoAsignado.calcularCosteJornada(this.horasReales);
    }

    public enum EstadoTarea {
    PENDIENTE, EN_PROCESO, FINALIZADA
}

    //GETTERS Y SETTER
    public String getCodigo() {return codigo;}
    public String getDescripcion() {return descripcion;}
    public int getHorasEstimadas() {return horasEstimadas;}
    public int getHorasReales() {return horasReales;}
    public EstadoTarea getEstado() {return estado;}
    public Empleado getEmpleadoAsignado() {return empleadoAsignado;}
    public void setEstado(EstadoTarea estado) {
        this.estado = estado;
    }
}
