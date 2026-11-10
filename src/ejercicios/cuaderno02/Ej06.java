package ejercicios.cuaderno02;

public class Ej06 {
    public static void main(String[] args) throws InterruptedException {
        Thread tic = new Thread(() -> repetir("tic", 1000), "tic");
        Thread tac = new Thread(() -> repetir("      tac", 1000), "tac");
        tic.start();
        // tac empieza 0,5 s después
        Thread.sleep(500);                     
        tac.start();
        tic.join();
        tac.join();
    }

    static void repetir(String texto, long pausa) {
        try {
            for (int i = 0; i < 4; i++) {
                System.out.println(texto);
                // el hilo descansa sin gastar CPU
                Thread.sleep(pausa);            
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
