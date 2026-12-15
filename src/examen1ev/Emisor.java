package examen1ev;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.TimeUnit;

import ejercicios.cuaderno0.Lanzador;

public class Emisor {

    static final Path FICHERO_MENSAJES = Path.of("mensajes.txt");

    static final List<String> MENSAJES_EJEMPLO = List.of(
            "Mañana a las 9 salimos hacia León.",
            "¿Quién trajo el café? ¡Qué rico!",
            "Zorro, yate y xilófono: XYZ.",
            "",
            "El código secreto es PSP-2026.");

    public static void main(String[] args) throws IOException, InterruptedException {
        crearFicheroMensajes();
        
        //1
        List<String> mensajes = Files.readAllLines(FICHERO_MENSAJES,StandardCharsets.UTF_8);
        
        //2
        ProcessBuilder pb = Lanzador.para("examen1ev.Cifrador", "j");
        pb.redirectError(ProcessBuilder.Redirect.INHERIT);
        Process hijo = pb.start();
        
        //4
        PrintWriter aHijo = new PrintWriter(hijo.getOutputStream(), true, StandardCharsets.UTF_8);
        for (String linea : mensajes) {
        	aHijo.println(linea);
        }
        
        //6
        aHijo.println("SALIR");
        aHijo.close();
        
        BufferedReader deHijo = new BufferedReader(
				new InputStreamReader(hijo.getInputStream(),StandardCharsets.UTF_8));
        //Como el hijo nos devuelve un único mensaje
        String respuestaHijo = deHijo.readLine();
        
        //8
        // Recoger la salida del hijo, System.exit()
	      if  (!hijo.waitFor(10, TimeUnit.SECONDS)) {
	    	  hijo.destroyForcibly();
	      }
	  
	      int salida = hijo.waitFor();
        
        System.out.println("Respuesta del hijo: " + respuestaHijo);
        System.out.println("Código de salida: " + salida);
    }

    /**
     * El programa se ejecuta en ~/PSP-Practicas de la máquina virtual, que se borra
     * en cada ejecución: allí no están los ficheros de tu proyecto. Por eso lo
     * primero es crear mensajes.txt. Si ya existe, no se toca.
     */
    static void crearFicheroMensajes() throws IOException {
        if (Files.notExists(FICHERO_MENSAJES)) {
            Files.write(FICHERO_MENSAJES, MENSAJES_EJEMPLO, StandardCharsets.UTF_8);
        }
    }
}
