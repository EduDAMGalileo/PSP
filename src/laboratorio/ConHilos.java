package laboratorio;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ConHilos {

	public static void main(String[] args) throws Exception {
		Runnable copia = () -> System.out.println("Copia hecha en "
				+ Thread.currentThread().getName());

		Thread hilo = new Thread(copia);
		hilo.start();
		hilo.join();

		try (ExecutorService ejecutor = Executors.newFixedThreadPool(2)) {
			ejecutor.submit(copia);
			ejecutor.submit(copia);
		}

		List<Callable<String>> tareas = List.of(
				() -> "copia: 120 ficheros",
				() -> "temporales: 35 MB liberados");
		try (ExecutorService ejecutor = Executors.newFixedThreadPool(2)) {
			for (Future<String> f : ejecutor.invokeAll(tareas)) {
				System.out.println(f.get());
			}
		}
	}
}
