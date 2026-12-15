package laboratorio;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public class Resultados {

	public static void main(String[] args) throws Exception {
		List<Callable<String>> tareas = new ArrayList<>();
		tareas.add(() -> "copia: 120 ficheros");
		tareas.add(() -> {
			Thread.sleep(200);
			return "temporales: 35 MB liberados";
		});
		tareas.add(() -> "informe: enviado");

		List<String> resultados = new ArrayList<>();
		for (Callable<String> tarea : tareas) {
			resultados.add(tarea.call());
		}
		System.out.println(resultados);
	}
}
