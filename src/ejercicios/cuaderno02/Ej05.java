package ejercicios.cuaderno02;

public class Ej05 {
    public static void main(String[] args) throws InterruptedException {
        Thread hilo = new Thread(() -> {
            long suma = 0;
            for (long i = 1; i <= 2_000_000_000; i++) {
                suma += i;
            }
            System.out.println("  el hilo ha calculado " + suma);
        }, "calculador");

        hilo.start();
        System.out.println("main espera al calculador...");
        // espera a que termine
        hilo.join();                            
        System.out.println("main: el calculador ha terminado");
    }
}
