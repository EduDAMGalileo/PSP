package examen1ev;

import java.util.Scanner;

/**
 * Problema resuelto (Programación, 1º DAM): cifrado César por consola.
 *
 * Pide un desplazamiento y una frase, y muestra la frase cifrada.
 * Solo se desplazan las letras del alfabeto inglés (A-Z y a-z),
 * conservando mayúsculas y minúsculas. El resto de caracteres
 * (espacios, números, signos, ñ, vocales con tilde...) se copian sin cambios.
 *
 * Ejemplo con desplazamiento 3:  "Hola, Zoe"  ->  "Krod, Crh"
 */
public class CesarConsola {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Desplazamiento (1-25): ");
        int desplazamiento = Integer.parseInt(teclado.nextLine());

        System.out.print("Frase: ");
        String frase = teclado.nextLine();

        System.out.println("Cifrada: " + cifrar(frase, desplazamiento));
        teclado.close();
    }

    /** Devuelve el texto cifrado con el desplazamiento indicado (1-25). */
    public static String cifrar(String texto, int desplazamiento) {
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                c = (char) ('A' + (c - 'A' + desplazamiento) % 26);
            } else if (c >= 'a' && c <= 'z') {
                c = (char) ('a' + (c - 'a' + desplazamiento) % 26);
            }
            resultado.append(c);
        }
        return resultado.toString();
    }
}
