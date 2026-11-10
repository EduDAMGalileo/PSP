package hilos;

public class EjemploLambdas {

    public static void main(String[] args) throws InterruptedException {

        // ========================================================
        // FORMA 1: Clase anónima tradicional (mucho código repetitivo)
        // ========================================================
        Runnable tareaAnonima = new Runnable() {
            @Override
            public void run() {
                System.out.println("1. [Clase anónima] Ejecutándose en: " 
                        + Thread.currentThread().getName());
            }
        };
        Thread hilo1 = new Thread(tareaAnonima, "Hilo-Anonimo");
        hilo1.start();
        // Esperamos a que termine para que la salida salga ordenada
        hilo1.join(); 

        // ========================================================
        // FORMA 2: Expresión Lambda guardada en una variable
        // ========================================================
        // Como Runnable solo tiene un método (run), Java sabe que () representa
        // los argumentos de run() y lo que va tras -> es el cuerpo del método.
        Runnable tareaLambda = () -> System.out.println("2. [Lambda con variable] Ejecutándose en: " 
                + Thread.currentThread().getName());

        Thread hilo2 = new Thread(tareaLambda, "Hilo-Lambda");
        hilo2.start();
        hilo2.join();

        // ========================================================
        // FORMA 3: Lambda directa (en línea, sin variable intermedia)
        // ========================================================
        // Esta es la forma más común en el día a día para tareas sencillas.
        Thread hilo3 = new Thread(() -> System.out.println("3. [Lambda en línea] Ejecutándose en: " 
                + Thread.currentThread().getName()), "Hilo-Directo");
        hilo3.start();
        hilo3.join();

        // ========================================================
        // EXTRA: ¿Y si la tarea tiene varias líneas de código?
        // ========================================================
        // Si necesitas más de una instrucción, simplemente abres llaves { }
        new Thread(() -> {
            String nombre = Thread.currentThread().getName();
            System.out.println("4. [Lambda con bloque { }] Iniciando tarea en: " + nombre);
            System.out.println("   Finalizando tarea en: " + nombre);
        }, "Hilo-Bloque").start();
    }
}