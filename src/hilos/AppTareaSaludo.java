package hilos;

public class AppTareaSaludo {
	public static void main(String[] args) {
		Runnable tarea = new TareaSaludo("Edu");
		Thread t = new Thread(tarea, "saludador");
		t.start();

	}

}
