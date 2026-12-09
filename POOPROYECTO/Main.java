package Entorno_D.POOPROYECTO;

public class Main {
    public static void main(String[] args) {
    // OBJETOS DE CADA CLASE
        ProjectManager pm = new ProjectManager("PM-01", "Laura Méndez", 60.0, true, 300.0);
        DesarrolladorSenior senior = new DesarrolladorSenior("SR-01", "Carlos Ruiz", 48.0, true, 0.0);
        DesarrolladorJunior junior1 = new DesarrolladorJunior("JR-01", "Ana Gómez", 22.0, true, senior);
        DesarrolladorJunior junior2 = new DesarrolladorJunior("JR-02", "Luis Torres", 20.0, true, senior);

        // CREAR OBJETOS DE PROYECTOS Y ASIGNARLOS
        ProyectoSoftware proyectoAlfa = new ProyectoSoftware("Portal E-Commerce B2B (Alfa)", "Logística Global S.A.", 4500.0, pm);
        proyectoAlfa.agregarEmpleado(senior);
        ProyectoSoftware proyectoBeta = new ProyectoSoftware("App Móvil Corporativa (Beta)", "Finanzas Norte S.L.", 3200.0, pm);
        proyectoBeta.agregarEmpleado(senior);

        // ASIGNAR TRABAJADORES
        proyectoAlfa.agregarEmpleado(junior1);

        // AÑADIR EL MISMO A OTRO PROYECTO
        proyectoBeta.agregarEmpleado(junior1);
        proyectoBeta.agregarEmpleado(junior2);

        // CREAR TAREAS Y PONER COSTES PARA CALCULARLOS
        Tarea t1 = new Tarea("T-101", "Modelo de Datos", 10); //TAREA 1
        t1.asignarEmpleado(senior);
        t1.imputarHoras(10);
        t1.setEstado(Tarea.EstadoTarea.FINALIZADA);

        Tarea t2 = new Tarea("T-102", "API Rest Auth", 15); // TAREA 2
        t2.asignarEmpleado(junior1);
        t2.imputarHoras(15); // EN_PROCESO POR DEFAULT

        Tarea t3 = new Tarea("T-103", "Frontend UI", 12); // TAREA 3
        t3.asignarEmpleado(pm);

        proyectoAlfa.agregarTarea(t1);
        proyectoAlfa.agregarTarea(t2);
        proyectoAlfa.agregarTarea(t3);

        Tarea t4 = new Tarea("T-201", "Diseño Arquitectura", 8); // TAREA 4
        t4.asignarEmpleado(senior);
        t4.imputarHoras(8);
        t4.setEstado(Tarea.EstadoTarea.FINALIZADA);

        Tarea t5 = new Tarea("T-202", "Pantallas Login", 10); // TAREA 5
        t5.asignarEmpleado(junior2);
        t5.imputarHoras(5);

        proyectoBeta.agregarTarea(t4);
        proyectoBeta.agregarTarea(t5);

        // MOSTRAR INFORMES DE AMBOS PROYECTOS
        proyectoAlfa.generarInforme();
        proyectoBeta.generarInforme();
    }
}