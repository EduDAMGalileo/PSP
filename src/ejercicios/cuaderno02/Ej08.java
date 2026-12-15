package ejercicios.cuaderno02;

	public class Ej08 {
	    public static void main(String[] args) throws InterruptedException {
	        Object cerrojo = new Object();
	        Thread hilo = new Thread(() -> {
	            try {
	            	// TIMED_WAITING
	                Thread.sleep(500);            
	            } catch (InterruptedException e) {
	                return;
	            }
	            long n = 0;
	           //RUNNABLE
	            for (long i = 0; i < 400_000_000L; i++) {     
	                n += i % 3;
	            }
	            //	BLOCKED si otro lo tiene
	            synchronized (cerrojo) {            
	                System.out.println("  el hilo consigue el cerrojo (" + n + ")");
	            }
	        }, "observado");
	
	        System.out.println("antes de start: " + hilo.getState());
	        synchronized (cerrojo) {// main coge el cerrojo
	            hilo.start();
	            for (int i = 0; i < 6; i++) {
	                Thread.sleep(400);
	                System.out.println("a los " + (i + 1) * 400 + " ms: "
	                        + hilo.getState());
	            }
	        } // el main suelta el cerrojo
	        hilo.join();
	        System.out.println("al final: " + hilo.getState());
	    }
	}
