package ejercicios.cuaderno02;

public class Ej03_Run_vs_Start {
    public static void main(String[] args) {
        Runnable tarea = () -> System.out.println("La tarea la ejecuta: "
                + Thread.currentThread().getName());

        Thread hilo = new Thread(tarea, "trabajador");
        System.out.println("--- con run()");
        // ¡solo es una llamada normal!
        hilo.run();                             
        System.out.println("--- con start()");
        hilo.start();
    }
}
