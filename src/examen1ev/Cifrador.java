package examen1ev;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class Cifrador {
	public static void main(String[] args) throws IOException {
		//3
		int desplazamiento=0;
		if (args.length==0 || Integer.parseInt(args[0])<0 || Integer.parseInt(args[0]) > 25) {
			System.exit(2);
		} else {
			desplazamiento =Integer.parseInt(args[0]);
		}
		
		//Todos los recursos del hijo, los creamos a la vez
		BufferedReader entrada = new BufferedReader(
				new InputStreamReader(System.in,StandardCharsets.UTF_8));
		PrintWriter salida = new PrintWriter(System.out, true, StandardCharsets.UTF_8);
		PrintWriter fichero = new PrintWriter("cifrado.txt", StandardCharsets.UTF_8);
		
		// 5
		String linea;
		while((linea = entrada.readLine())!=null) {
			// 7
			if (linea.equals("SALIR")) {
				fichero.close();
				salida.println("ADIOS");
				System.exit(0);
			}
			fichero.println(CesarConsola.cifrar(linea, desplazamiento));
		}
		fichero.close();
		
	}

}
