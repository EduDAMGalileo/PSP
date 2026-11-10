package ejercicios.cuaderno02;

public class Ej01_HiloMain {
    public static void main(String[] args) {
        Thread yo = Thread.currentThread();
        System.out.println("Me ejecuta el hilo: " + yo.getName());
        System.out.println("Su identificador:   " + yo.threadId());
        System.out.println("Su estado:          " + yo.getState());
    }
}
