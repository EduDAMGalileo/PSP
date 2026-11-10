package ejercicios.cuaderno02;

/** Un hilo creado heredando de Thread. */
public class Saludador extends Thread {
    private final String saludo;

    public Saludador(String nombre, String saludo) {
    	// el nombre del hilo
        super(nombre);                          
        this.saludo = saludo;
    }

    @Override
    public void run() {                         
        System.out.println(getName() + " dice: " + saludo);
    }
}
