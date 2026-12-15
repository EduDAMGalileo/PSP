package laboratorio;

import java.util.ArrayList;
import java.util.List;

public class Planificador {

	private final List<Runnable> tareas = new ArrayList<>();

	public void anadir(Runnable tarea) {
		tareas.add(tarea);
	}

	public void ejecutarTodas() {
		int n = 1;
		for (Runnable tarea : tareas) {
			System.out.print("[" + n + "] ");
			tarea.run();
			n++;
		}
	}
}
