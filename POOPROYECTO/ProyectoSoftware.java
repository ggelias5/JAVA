package Entorno_D.POOPROYECTO;

import java.util.ArrayList;

public class ProyectoSoftware { // HECHO (SIN RELACIONES )

    private String nombreProyecto;
    private String cliente;
    private double presupuestoMaximo;
    private ProjectManager managerResponsable;
    private ArrayList<Empleado> equipoTrabajo;
    private ArrayList<Tarea> listaTareas;

    public ProyectoSoftware(String nombreProyecto, String cliente, double presupuestoMaximo, ProjectManager managerResponsable) { // CONSTRUCTOR
        this.nombreProyecto = nombreProyecto;
        this.cliente = cliente;
        this.presupuestoMaximo = presupuestoMaximo;
        this.managerResponsable = managerResponsable;
        this.equipoTrabajo = new ArrayList<>();
        this.listaTareas = new ArrayList<>();
        if (managerResponsable != null) {
            agregarEmpleado(managerResponsable); }
    }

    public double getPresupuestoMaximo(){return this.presupuestoMaximo;}
    public String getNombreProyecto(){return this.nombreProyecto;}
    public void agregarEmpleado(Empleado emp) {
        if (emp == null || equipoTrabajo.contains(emp)) {
            return;
        }

        if (emp instanceof DesarrolladorJunior) {
            DesarrolladorJunior junior = (DesarrolladorJunior) emp;
            int actuales = (junior.getProyectoAsignado() != null) ? 1 : 0;

            if (junior.puedeAsignarseAProyecto(actuales)) { // SI NO ESTA LO AÑADE 
                junior.setProyectoAsignado(this);
                equipoTrabajo.add(junior);
            } else {    // SI ESTÁ YA EN UN PROYECTO LO AVISA
                System.out.println("==========================================================================");
                System.out.printf("[ALERTA SISTEMA]: El DesarrolladorJunior '%s' ya está asignado/a%n", junior.getNombre());
                System.out.printf("al '%s' y NO puede sumarse a un segundo proyecto.%n",
                        junior.getProyectoAsignado().getNombreProyecto());
                System.out.println("==========================================================================");
            }

        } else if (emp instanceof DesarrolladorSenior) {
            DesarrolladorSenior senior = (DesarrolladorSenior) emp;
            if (senior.puedeAsignarseAProyecto(senior.getListaProyectos().size())) {
                senior.getListaProyectos().add(this);
                equipoTrabajo.add(senior);
            }

        } else if (emp instanceof ProjectManager) {
            ProjectManager pm = (ProjectManager) emp;
            if (pm.puedeAsignarseAProyecto(pm.getListaProyectosLiderados().size())) {
                if (!pm.getListaProyectosLiderados().contains(this)) {
                    pm.getListaProyectosLiderados().add(this);
                }
                this.managerResponsable = pm;
                equipoTrabajo.add(pm);
            }
        }
    }
    public void agregarTarea(Tarea tarea) {
        if (tarea != null) {
            this.listaTareas.add(tarea);}
    }
    public double calcularCosteTotal() {
        double costeTotal = (managerResponsable != null) ? managerResponsable.getPlusGestion() : 0.0;
        for (Tarea t : listaTareas) {
            costeTotal += t.calcularCosteTarea();}
        return costeTotal;
    }
    public double calcularProgreso() {
        if (listaTareas.isEmpty()) {return 0.0;}
        int finalizadas = 0;
        for (Tarea t : listaTareas) {
            if (t.getEstado() == Tarea.EstadoTarea.FINALIZADA) {finalizadas++;}
        }
        return (finalizadas * 100.0) / listaTareas.size();
    }

    // INFORME COMPLETO DEL PROYECTO
    public void generarInforme() {
    double costeAcumulado = calcularCosteTotal();
        double margenRestante = presupuestoMaximo - costeAcumulado;

        System.out.println("==========================================================================");
        System.out.println("  PANEL DE CONTROL DE PROYECTO - DEVSTUDIO S.L.");
        System.out.println("==========================================================================");
        System.out.printf("  PROYECTO:   %s%n", nombreProyecto);
        if (managerResponsable != null) {
            System.out.printf("  MANAGER:    %s (PM) | Plus Gestión: +%.2f€%n",
                    managerResponsable.getNombre(), managerResponsable.getPlusGestion());
        }
        System.out.printf("  CLIENTE:    %s%n", cliente);
        System.out.printf("  ESTADO:     %.0f%% Completado%n", calcularProgreso());
        System.out.println();

        System.out.println("  EQUIPO ASIGNADO:");
        for (Empleado emp : equipoTrabajo) {
            emp.mostrarFicha();
        }
        System.out.println();

        System.out.println("  LISTADO DE TAREAS:");
        if (listaTareas.isEmpty()) {
            System.out.println("  (Sin tareas registradas)");
        } else {
            for (Tarea t : listaTareas) {
                String icono;
                String estadoTexto;
                switch (t.getEstado()) {
                    case FINALIZADA:
                        icono = "[✓]";
                        estadoTexto = "DONE";
                        break;
                    case EN_PROCESO:
                        icono = "[⌛]";
                        estadoTexto = "IN_PROGRESS";
                        break;
                    default:
                        icono = "[X]";
                        estadoTexto = "PENDING";
                        break;
                }
                String nombreAsignado = (t.getEmpleadoAsignado() != null)
                        ? t.getEmpleadoAsignado().getNombre()
                        : "Sin asignar";

                System.out.printf("  %s %s | %-20s (Asignado: %-13s) | %2dh | %s%n",
                        icono, t.getCodigo(), t.getDescripcion(), nombreAsignado, t.getHorasReales(), estadoTexto);
            }
        }
        System.out.println();
        System.out.println("  RESUMEN FINANCIERO:");
        System.out.printf("  * Coste Acumulado:  %,.2f €%n", costeAcumulado);
        System.out.printf("  * Presupuesto Máx:  %,.2f € (Margen restante: %,.2f €)%n", presupuestoMaximo, margenRestante);
        System.out.println("==========================================================================\n");
    }
    
}
