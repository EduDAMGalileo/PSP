package hilos;

public class StartVsRun {

    public static void main(String[] args) throws InterruptedException {

        // ==============================================================
        // EL ERROR: LLAMAR A run() DIRECTAMENTE
        // ==============================================================
        System.out.println("=== LLAMANDO A run() DIRECTAMENTE ===");

        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println(Thread.currentThread().getName() + ": B " + i);
            }
        }, "Hilo-B");

        // ERROR: Esto NO crea un hilo nuevo; se ejecuta en el hilo 'main'
        t1.run(); 

        // Como nunca se llamó a start(), el objeto t1 sigue sin arrancar
        System.out.println("estado de t1: " + t1.getState() + "  <- El hilo nunca arrancó\n");


        // ==============================================================
        // LA FORMA CORRECTA: LLAMAR A start()
        // ==============================================================
        System.out.println("=== LLAMANDO A start() (FORMA CORRECTA) ===");

        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println(Thread.currentThread().getName() + ": " + i);
            }
        }, "Hilo-C");

        System.out.println("Estado antes de start(): " + t2.getState());
        
        // start() sí crea el hilo en el sistema operativo y ejecuta run() en paralelo
        t2.start(); 
        
        t2.join(); // Esperamos a que termine
        System.out.println("Estado después de terminar: " + t2.getState() + "\n");


        // ==============================================================
        // ERROR: INTENTAR ARRANCAR UN HILO DOS VECES
        // ==============================================================
        System.out.println("=== INTENTO DE REUTILIZAR UN HILO ===");

        Thread t3 = new Thread(() -> System.out.println("Trabajando en: " + Thread.currentThread().getName()));
        t3.start();
        t3.join(); // Esperamos a que termine su ciclo de vida

        try {
            System.out.println("Intentando llamar a t3.start() otra vez...");
            t3.start(); // ¡LANZA EXCEPCIÓN! Un hilo terminado no puede revivir
        } catch (IllegalThreadStateException e) {
            System.out.println("--> Excepción capturada con éxito: " + e.getClass().getSimpleName());
            System.out.println("--> Motivo: Un objeto Thread es de un solo uso.\n");
        }


        // ==============================================================
        // LA SOLUCIÓN: REUTILIZAR EL RUNNABLE (NO EL THREAD)
        // ==============================================================
        System.out.println("=== 4. SOLUCIÓN CORRECTA: REUTILIZAR LA TAREA ===");

        // La tarea (Runnable) sí es reutilizable infinitas veces:
        Runnable tarea = () -> System.out.println("Tarea ejecutada en " + Thread.currentThread().getName());

        // Si necesitas repetirla, creas un nuevo Thread con esa misma tarea:
        new Thread(tarea, "Nuevo-Hilo-1").start();
        new Thread(tarea, "Nuevo-Hilo-2").start();
    }
}