package hilos;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class CicloVida {

    public static void main(String[] args) throws InterruptedException, IOException {

        Thread dormilon = new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
            	// Buena práctica: restaura el estado de interrupción
                Thread.currentThread().interrupt(); 
            }
        }, "dormilón");

        // NEW
        System.out.println("antes de start:         " + dormilon.getState()); 
        dormilon.start();
        Thread.sleep(100);
        //TIMED_WAITING
        System.out.println("durmiendo (sleep):      " + dormilon.getState()); 
        dormilon.join();
        // TERMINATED
        System.out.println("tras join:              " + dormilon.getState()); 


        // =================================================================
        // LA TRAMPA DE RUNNABLE: PARADO EN E/S (readLine en un socket)
        // =================================================================
        //Esto de los sockets se ve más adelante, es para ver el estado
        try (ServerSocket servidor = new ServerSocket(0)) { 
            int puerto = servidor.getLocalPort();

            Thread lectorSocket = new Thread(() -> {
                try (Socket s = new Socket("localhost", puerto);
                     BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()))) {
                    
                    // El hilo se queda aquí PARADO esperando a que el servidor envíe datos
                    br.readLine(); 
                    
                } catch (IOException ignored) {}
            }, "lector-socket");

            lectorSocket.start();

            // El servidor acepta la conexión, pero NO envía nada todavía
            try (Socket conexion = servidor.accept()) {
            	// Damos tiempo a que llegue a br.readLine()
            	Thread.sleep(100); 
                
                // ¡OJO! Está 100% detenido esperando red (0% CPU), pero Java dice RUNNABLE:
                System.out.println("parado en readLine():   " + lectorSocket.getState());
            } // Al cerrar 'conexion' aquí, readLine() recibe fin de flujo y el hilo termina
            
            lectorSocket.join();
        }


        // =================================================================
        // BONUS: VER WAITING Y BLOCKED
        // =================================================================
        // Nuevamente es para ver los estados, esto se explica en detalle más adelante
        Object cerrojo = new Object();

        // WAITING (con wait)
        Thread esperando = new Thread(() -> {
            synchronized (cerrojo) {
                try {
                    cerrojo.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "esperando");

        esperando.start();
        Thread.sleep(100);
        // WAITING
        System.out.println("parado en wait():       " + esperando.getState());
        synchronized (cerrojo) {
        	// Lo despertamos para que pueda terminar
            cerrojo.notify(); 
        }
        esperando.join();

        // BLOCKED (intentando entrar en synchronized ocupado)
        Thread bloqueado = new Thread(() -> {
            synchronized (cerrojo) {
                // Solo intenta adquirir el cerrojo
            }
        }, "bloqueado");

        synchronized (cerrojo) {
            bloqueado.start();
            // main retiene el cerrojo mientras el otro intenta entrar
            Thread.sleep(100); 
            // BLOCKED
            System.out.println("synchronized ocupado:   " + bloqueado.getState()); 
        }
        bloqueado.join();
    }
}