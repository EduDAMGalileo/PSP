package ejercicios.cuaderno02;

public class Ej02_SegundoHilo {
    public static void main(String[] args) {
        Runnable tarea = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("  hilo nuevo: " + i);
            }
        };
        Thread hilo = new Thread(tarea);
        hilo.start();                           

        for (int i = 1; i <= 5; i++) {
            System.out.println("main: " + i);
        }
    }
}
