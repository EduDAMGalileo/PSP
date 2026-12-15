package laboratorio;

import java.util.concurrent.Callable;

public class Reintentos {

	public static <T> T conReintentos(Callable<T> tarea, int intentos)
			throws Exception {
		Exception ultima = null;
		for (int i = 1; i <= intentos; i++) {
			try {
				T resultado = tarea.call();
				System.out.println("Intento " + i + ": bien");
				return resultado;
			} catch (Exception e) {
				System.out.println("Intento " + i + ": falla ("
						+ e.getMessage() + ")");
				ultima = e;
			}
		}
		throw ultima;
	}
}
