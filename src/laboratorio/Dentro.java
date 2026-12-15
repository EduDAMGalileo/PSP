package laboratorio;

public class Dentro {

	private final String nombre = "servidor-1";

	public static void main(String[] args) {
		new Dentro().probar();
	}

	void probar() {
		Runnable anonima = new Runnable() {
			@Override
			public void run() {
				System.out.println("anonima: " + this.getClass().getName());
			}
		};
		Runnable lambda = () -> System.out.println("lambda: " + this.getClass().getName() + " (" + nombre + ")");

		anonima.run();
		lambda.run();
		System.out.println("Clase: " + lambda.getClass().getName());
		System.out.println("Es un Runnable: " + (lambda instanceof Runnable));

		Runnable divide = () -> System.out.println(10 / 0);
		divide.run();
	}
}
