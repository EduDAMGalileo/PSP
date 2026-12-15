package hilos;

import java.util.List;

public class EntregarDatos {

	// CON UNA CLASE: los datos entran por el constructor y se guardan en atributos
	static class TareaSaludo implements Runnable {
		private final String nombre;
		private final int veces;

		public TareaSaludo(String nombre, int veces) {
			this.nombre = nombre;
			this.veces = veces;
		}

		@Override
		public void run() {
			for (int i = 1; i <= veces; i++) {
				System.out.println("Hola, " + nombre + " (" + i + "/" + veces + ")");
			}
		}
	}

	public static void main(String[] args) {

		// A) Pasando datos mediante el constructor de una clase
		new Thread(new TareaSaludo("Carlos", 2)).start();
		new Thread(new TareaSaludo("Elena", 2)).start();

		// B) Pasando datos a una lambda dentro de un for clásico
		for (int i = 0; i < 3; i++) {
			// Necesario: copiamos 'i' para que sea efectivamente final
			final int n = i; 
			new Thread(() -> System.out.println("tarea " + n)).start();
		}

		// C) Pasando datos a una lambda dentro de un for-each
		for (String nombre : List.of("a", "b", "c")) {
			// Aquí 'nombre' nace nuevo en cada vuelta, así que ya es efectivamente final
			new Thread(() -> System.out.println("nombre " + nombre)).start();
		}
	}
}