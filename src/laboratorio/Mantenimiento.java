package laboratorio;

public class Mantenimiento {

	public static void main(String[] args) {
		Mantenimiento m = new Mantenimiento();
		Planificador planificador = new Planificador();

		planificador.anadir(() -> m.copiar());
		planificador.anadir(m::copiar);
		planificador.anadir(Mantenimiento::limpiar);
		planificador.ejecutarTodas();
	}

	void copiar() {
		System.out.println("Copia de seguridad hecha");
	}

	static void limpiar() {
		System.out.println("Temporales borrados");
	}
}
