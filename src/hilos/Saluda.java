package hilos;

public class Saluda extends Thread {
    private final String quien;

    public Saluda(String quien) {
        super("hilo-" + quien);        
        this.quien = quien;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(Thread.currentThread().getName()
                    + ": " + quien + " " + i);
        }
    }
}
