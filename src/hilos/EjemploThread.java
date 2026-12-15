package hilos;

public class EjemploThread {

    public static void main(String[] args) {
        // currentThread(): Obtiene la referencia al hilo que se está ejecutando en este momento (main)
        Thread hiloPrincipal = Thread.currentThread();
        System.out.println("Iniciando programa en el hilo: " + hiloPrincipal.getName());

        // Definimos una tarea usando Runnable
        Runnable tarea = () -> {
            Thread yo = Thread.currentThread();
            System.out.println("[" + yo.getName() + "] Iniciado. Prioridad: " + yo.getPriority());

            try {
                for (int i = 1; i <= 3; i++) {
                    System.out.println("[" + yo.getName() + "] Ejecutando paso " + i);
                    // sleep(): Pausa este hilo durante 1000 milisegundos (1 segundo)
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                // Si llaman a interrupt() mientras el hilo duerme, salta esta excepción
                System.out.println("[" + yo.getName() + "] ¡Me interrumpieron! Deteniendo mi tarea.");
                return;
            }

            System.out.println("[" + yo.getName() + "] Tarea terminada con éxito.");
        };

        // Creamos dos hilos con la misma tarea
        Thread hilo1 = new Thread(tarea);
        Thread hilo2 = new Thread(tarea);

        // setName(): Cambia el nombre del hilo (útil para depurar)
        hilo1.setName("Trabajador-1");
        hilo2.setName("Trabajador-2");

        // setPriority(): Sugiere al sistema operativo la importancia del hilo (de 1 a 10)
        hilo1.setPriority(Thread.MAX_PRIORITY); 
        hilo2.setPriority(Thread.MIN_PRIORITY);

        // getState(): Devuelve el estado actual del hilo (aquí todavía será NEW)
        System.out.println("Estado de " + hilo1.getName() + " antes de start(): " + hilo1.getState());

        // start(): Crea el hilo del sistema y llama internamente a run()
        hilo1.start();
        hilo2.start();

        // isAlive(): Comprueba si el hilo ha iniciado y aún no ha terminado
        System.out.println("¿" + hilo1.getName() + " está vivo?: " + hilo1.isAlive());

        try {
            // Pausamos el hilo main medio segundo para dejar que los otros hilos arranquen
            Thread.sleep(500);
            
            // Mientras hilo1 está en su Thread.sleep(1000), su estado será TIMED_WAITING
            System.out.println("Estado de " + hilo1.getName() + " mientras duerme: " + hilo1.getState());

            // interrupt(): Envía una señal de interrupción a hilo2
            System.out.println("Main: Voy a interrumpir a " + hilo2.getName());
            hilo2.interrupt();

            // join(): Hace que el hilo actual (main) espere hasta que hilo1 termine
            System.out.println("Main: Esperando a que " + hilo1.getName() + " termine...");
            hilo1.join();
            hilo2.join();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Al terminar, el estado es TERMINATED y isAlive() devuelve false
        System.out.println("Estado final de " + hilo1.getName() + ": " + hilo1.getState());
        System.out.println("¿" + hilo1.getName() + " sigue vivo?: " + hilo1.isAlive());

        // --- EJEMPLO DE HILO DAEMON (SEGUNDO PLANO) ---
        Thread hiloDaemon = new Thread(() -> {
            while (true) {
                try {
                    System.out.println("[Daemon] Trabajando en segundo plano...");
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });

        // setDaemon(true): Indica que este hilo NO impedirá que la aplicación se cierre.
        // DEBE llamarse antes de start().
        hiloDaemon.setDaemon(true);
        hiloDaemon.start();

        try {
            Thread.sleep(700); // Dejamos que el daemon imprima un par de veces
        } catch (InterruptedException ignored) {}

        System.out.println("Main ha terminado. La JVM cerrará el hilo Daemon automáticamente.");
    }
}