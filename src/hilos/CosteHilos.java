package hilos;

import java.time.Duration;

public class CosteHilos {

	//Ya veremos esto con calma, que no cunda el pánico
    public static void main(String[] args) throws InterruptedException {
        int n = 1_000;

        System.out.println("=== 1. MEDICIÓN DE TIEMPO (Crear, ejecutar y esperar) ===");
        probarHilosPlataforma(n);
        probarHilosVirtuales(n);

        System.out.println("\n=== 2. MEDICIÓN DE MEMORIA Y ESCALABILIDAD ===");
        System.out.println("Los hilos de plataforma reservan ~1 MB de memoria de pila (stack) en el SO.");
        System.out.println("Probando a mantener 100.000 hilos virtuales vivos a la vez...");
        
        probarEscalabilidadVirtuales(100_000);
    }

    // --- HILOS DE PLATAFORMA (Tradicionales, 1 a 1 con el Sistema Operativo) ---
    private static void probarHilosPlataforma(int n) throws InterruptedException {
        long t0 = System.nanoTime();
        Thread[] hilos = new Thread[n];

        for (int i = 0; i < n; i++) {
        	// Hilo de plataforma clásico
            hilos[i] = new Thread(() -> { }); 
            hilos[i].start();
        }

        for (Thread t : hilos) {
            t.join();
        }

        long tiempoMs = (System.nanoTime() - t0) / 1_000_000;
        System.out.println(n + " hilos de plataforma:  " + tiempoMs + " ms");
    }

    // --- HILOS VIRTUALES (Java 21+, gestionados por la JVM) ---
    private static void probarHilosVirtuales(int n) throws InterruptedException {
        long t0 = System.nanoTime();
        Thread[] hilos = new Thread[n];

        for (int i = 0; i < n; i++) {
            // Se utiliza Thread.ofVirtual() para crearlos
            hilos[i] = Thread.ofVirtual().start(() -> { });
        }

        for (Thread t : hilos) {
            t.join();
        }

        long tiempoMs = (System.nanoTime() - t0) / 1_000_000;
        System.out.println(n + " hilos virtuales:       " + tiempoMs + " ms");
    }

    // --- DEMOSTRACIÓN DE MEMORIA / ESCALABILIDAD ---
    private static void probarEscalabilidadVirtuales(int cantidad) throws InterruptedException {
        long t0 = System.nanoTime();
        Thread[] hilos = new Thread[cantidad];

        // Ponemos a dormir a todos los hilos durante 1 segundo para que coincidan vivos
        for (int i = 0; i < cantidad; i++) {
            hilos[i] = Thread.ofVirtual().start(() -> {
                try {
                    Thread.sleep(Duration.ofSeconds(1));
                } catch (InterruptedException ignored) {}
            });
        }

        for (Thread t : hilos) {
            t.join();
        }

        long tiempoMs = (System.nanoTime() - t0) / 1_000_000;
        System.out.println(cantidad + " hilos virtuales vivos a la vez terminaron en: " 
                + tiempoMs + " ms sin agotar la memoria.");
    }
}