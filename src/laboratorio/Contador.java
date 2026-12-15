package laboratorio;

public class Contador {

	private int hechas = 0;

	public static void main(String[] args) {
		new Contador().noche();
	}

	void noche() {
		Planificador planificador = new Planificador();
		planificador.anadir(() -> hechas++);
		planificador.anadir(() -> hechas++);
		planificador.anadir(() -> System.out.println("Hechas: " + hechas));
		System.out.println("Antes de ejecutar: " + hechas);
		planificador.ejecutarTodas();
		System.out.println();
		System.out.println("Despues de ejecutar: " + hechas);
	}
}
