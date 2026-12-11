package ahorcado;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Ahorcado juego = new Ahorcado();

        System.out.println("=== JUEGO DEL AHORCADO (v1.0) ===");

        while (!juego.haGanado() && !juego.haPerdido()) {
            System.out.println("\n" + juego.obtenerDibujo());
            System.out.println("Palabra: " + juego.obtenerProgresoFormateado());
            System.out.println("Fallos: " + juego.getFallos() + " / " + Ahorcado.MAX_FALLOS);
            System.out.print("Introduce una letra: ");

            String entrada = scanner.nextLine().trim();
            if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Entrada no válida. Escribe una única letra.");
                continue;
            }

            char letra = entrada.charAt(0);
            if (juego.procesarLetra(letra)) {
                System.out.println("¡Bien! La letra '" + Character.toUpperCase(letra) + "' está en la palabra.");
            } else {
                System.out.println("Fallaste. La letra '" + Character.toUpperCase(letra) + "' no está.");
            }
        }

        System.out.println("\n" + juego.obtenerDibujo());
        if (juego.haGanado()) {
            System.out.println("¡VICTORIA! Has adivinado la palabra: " + juego.getPalabraSecreta());
        } else {
            System.out.println("DERROTA. Agotaste los intentos. La palabra era: " + juego.getPalabraSecreta());
        }

        scanner.close();
    }
}