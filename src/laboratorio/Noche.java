package laboratorio;

public class Noche {

	public static void main(String[] args) {
		Planificador planificador = new Planificador();

		planificador.anadir(new CopiaSeguridad());

		planificador.anadir(new Runnable() {
			@Override
			public void run() {
				System.out.println("Temporales borrados");
			}
		});

		planificador.anadir(() -> System.out.println("Informe enviado"));

		System.out.println("Tareas programadas");
		planificador.ejecutarTodas();
	}
}
