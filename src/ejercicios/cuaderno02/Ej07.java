package ejercicios.cuaderno02;

import java.util.ArrayList;
import java.util.List;

public class Ej07 {
    public static void main(String[] args) throws InterruptedException {
        Runnable recado = () -> {
            try {
            	// un recado de 1 segundo
                Thread.sleep(1000);             
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        long t0 = System.currentTimeMillis();
        for (int i = 0; i < 3; i++) {
        	// uno detrás de otro
            recado.run();                       
        }
        System.out.println("Seguidos: " + (System.currentTimeMillis() - t0) + " ms");

        t0 = System.currentTimeMillis();
        List<Thread> hilos = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            Thread h = new Thread(recado);
            // los tres a la vez
            h.start();                          
            hilos.add(h);
        }
        for (Thread h : hilos) {
            h.join();
        }
        System.out.println("A la vez: " + (System.currentTimeMillis() - t0) + " ms");
    }
}
