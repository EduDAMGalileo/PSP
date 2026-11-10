package hilos;

public class TareaSaludo implements Runnable {
    private final String quien;

    public TareaSaludo(String quien) {
        this.quien = quien;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName()
                + ": hola, " + quien);
    }
}
