package laboratorio;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Funcionales {

	public static void main(String[] args) {
		Supplier<String> hora = () -> "03:00";
		Consumer<String> avisar = t -> System.out.println("AVISO: " + t);
		Function<String, Integer> longitud = texto -> texto.length();
		Predicate<String> esLog = nombre -> nombre.endsWith(".log");

		avisar.accept("copia a las " + hora.get());
		System.out.println(longitud.apply("servidor-1"));
		System.out.println(esLog.test("error.log"));
		System.out.println(esLog.test("foto.png"));

		List<String> ficheros = new ArrayList<>();
		ficheros.add("a.log");
		ficheros.add("b.txt");
		ficheros.add("c.log");
		ficheros.removeIf(esLog);
		System.out.println(ficheros);

		List<String> servidores = List.of("web", "bd", "correo");
		servidores.forEach(avisar);
		servidores.forEach(System.out::println);
		Function<String, String> mayus = String::toUpperCase;
		System.out.println(mayus.apply("web"));
	}
}
