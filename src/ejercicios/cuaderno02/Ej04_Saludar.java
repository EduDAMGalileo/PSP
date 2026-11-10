package ejercicios.cuaderno02;

public class Ej04_Saludar {
    public static void main(String[] args) {
        new Saludador("ana", "hola").start();
        new Saludador("luis", "buenos días").start();
        new Saludador("eva", "qué tal").start();
        System.out.println("main ha lanzado a los tres");
    }
}
