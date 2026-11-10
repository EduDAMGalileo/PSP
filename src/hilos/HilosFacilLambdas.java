package hilos;

public class HilosFacilLambdas {

    public static void main(String[] args) {

        // ============================================================
        // Tarea de UNA SOLA LÍNEA
        // Sintaxis: () -> instruccion;
        // ============================================================
        new Thread(() -> System.out.println("Hola desde hilo 1")).start();


        // ============================================================
        // Tarea de VARIAS LÍNEAS (pones llaves { } como en un if o for)
        // Sintaxis: () -> { linea1; linea2; }
        // ============================================================
        new Thread(() -> {
            System.out.println("Paso 1: descargando archivo...");
            System.out.println("Paso 2: archivo guardado.");
        }).start();


        // ============================================================
        // Si el código ya está escrito en una función (el atajo ::)
        // En vez de: () -> procesar()
        // Pones:     HilosFacil::procesar
        // ============================================================
        new Thread(HilosFacilLambdas::procesar).start();
    }

    // Método que queremos que ejecute el hilo 3
    public static void procesar() {
        System.out.println("Procesando datos en otro hilo...");
    }
}