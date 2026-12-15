package hilos;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class JoinYSleep {

    public static void main(String[] args) throws InterruptedException {

        // =================================================================
        // PATRÓN DE DOS BUCLES CON join()
        // =================================================================
        List<String> ficheros = List.of("informe.pdf", "fotos.zip", "video.mp4");
        List<Thread> hilos = new ArrayList<>();

        long inicio = System.currentTimeMillis();

        // Bucle 1: Arrancamos TODOS los hilos primero.
        // (Si pusiéramos t.join() aquí dentro, sería secuencial y tardaría más)
        for (String fichero : ficheros) {
            Thread t = new Thread(() -> comprimir(fichero), "comprime-" + fichero);
            hilos.add(t);
            t.start();
        }

        // Bucle 2: Ahora esperamos a que TODOS terminen.
        for (Thread t : hilos) {
            t.join();
        }

        long total = System.currentTimeMillis() - inicio;
        System.out.println("Todos han terminado en " + total + " ms (el máximo individual).\n");


        // =================================================================
        // join(ms) CON PLAZO MÁXIMO + isAlive()
        // =================================================================
        Thread tareaLenta = new Thread(() -> {
            System.out.println("[Lenta] Empezando tarea de 2 segundos...");
            try {
            	// Desde Java 19 (antes: Thread.sleep(2000))
                Thread.sleep(Duration.ofSeconds(2)); 
                System.out.println("[Lenta] ¡Por fin terminé!");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "tarea-lenta");

        tareaLenta.start();

        System.out.println("[Main] Esperando como máximo 600 ms...");
        tareaLenta.join(600);

        // join(ms) no devuelve nada: comprobamos con isAlive() si acabó o venció el plazo
        if (tareaLenta.isAlive()) {
            System.out.println("[Main] Se agotó el plazo y la tarea sigue viva. Espero a que acabe del todo...");
            // Esperamos sin límite para terminar el programa ordenadamente
            tareaLenta.join(); 
        } else {
            System.out.println("[Main] Terminó dentro del plazo.");
        }
    }

    private static void comprimir(String fichero) {
        System.out.println("[" + Thread.currentThread().getName() + "] Comprimiendo...");
        try {
            // Simulamos distinta duración según el archivo
            long ms = fichero.equals("video.mp4") ? 900 : 400;
            Thread.sleep(Duration.ofMillis(ms));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("[" + Thread.currentThread().getName() + "] Terminado.");
    }
}