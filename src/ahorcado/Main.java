package ahorcado;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== JUEGO DEL AHORCADO (v1.1) ===");
        System.out.println("1. Modo 1 Jugador (contra la máquina)");
        System.out.println("2. Modo 2 Jugadores (turnos alternos)");
        System.out.print("Elige un modo (1 o 2): ");

        String opcion = scanner.nextLine().trim();
        boolean dosJugadores = opcion.equals("2");

        int victoriasJ1 = 0;
        int victoriasJ2 = 0;
        int derrotasJ1 = 0;
        int ronda = 1;
        boolean jugarOtra = true;

        while (jugarOtra) {
            System.out.println("\n--- RONDA " + ronda + " ---");
            Ahorcado juego;
            int adivinador = 1;

            if (dosJugadores) {
                int proponente = (ronda % 2 == 1) ? 1 : 2;
                adivinador = (proponente == 1) ? 2 : 1;

                String palabra = "";
                while (!esPalabraValida(palabra)) {
                    System.out.print("Jugador " + proponente + ", escribe la palabra secreta (solo letras): ");
                    palabra = scanner.nextLine().trim();
                    if (!esPalabraValida(palabra)) {
                        System.out.println("Palabra no válida. Usa solo letras y sin espacios.");
                    }
                }

                limpiarPantalla();
                System.out.println("Turno del Jugador " + adivinador + " para adivinar.");
                juego = new Ahorcado(palabra);
            } else {
                juego = new Ahorcado();
            }

            while (!juego.haGanado() && !juego.haPerdido()) {
                System.out.println("\n" + juego.obtenerDibujo());
                System.out.println("Palabra: " + juego.obtenerProgresoFormateado());
                System.out.println("Letras usadas: " + juego.obtenerLetrasUsadas());
                System.out.println("Fallos: " + juego.getFallos() + " / " + Ahorcado.MAX_FALLOS);
                System.out.print("Introduce una letra: ");

                String entrada = scanner.nextLine().trim();
                if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
                    System.out.println("Entrada no válida. Escribe una única letra.");
                    continue;
                }

                char letra = entrada.charAt(0);
                if (juego.yaUsada(letra)) {
                    System.out.println("Ya usaste la letra '" + Character.toUpperCase(letra) + "'. No cuenta como fallo.");
                    continue;
                }

                if (juego.procesarLetra(letra)) {
                    System.out.println("¡Bien! La letra '" + Character.toUpperCase(letra) + "' está en la palabra.");
                } else {
                    System.out.println("Fallaste. La letra '" + Character.toUpperCase(letra) + "' no está.");
                }
            }

            System.out.println("\n" + juego.obtenerDibujo());
            if (juego.haGanado()) {
                if (dosJugadores) {
                    System.out.println("¡VICTORIA del Jugador " + adivinador + "! Adivinó: " + juego.getPalabraSecreta());
                    if (adivinador == 1) victoriasJ1++; else victoriasJ2++;
                } else {
                    System.out.println("¡VICTORIA! Has adivinado la palabra: " + juego.getPalabraSecreta());
                    victoriasJ1++;
                }
            } else {
                if (dosJugadores) {
                    int proponente = (adivinador == 1) ? 2 : 1;
                    System.out.println("DERROTA del Jugador " + adivinador + ". Punto para el Jugador " + proponente + ". La palabra era: " + juego.getPalabraSecreta());
                    if (proponente == 1) victoriasJ1++; else victoriasJ2++;
                } else {
                    System.out.println("DERROTA. Agotaste los intentos. La palabra era: " + juego.getPalabraSecreta());
                    derrotasJ1++;
                }
            }

            if (dosJugadores) {
                System.out.println("Marcador -> Jugador 1: " + victoriasJ1 + " | Jugador 2: " + victoriasJ2);
            } else {
                System.out.println("Marcador -> Victorias: " + victoriasJ1 + " | Derrotas: " + derrotasJ1);
            }

            System.out.print("\n¿Quieres jugar otra ronda? (s/n): ");
            String respuesta = scanner.nextLine().trim().toLowerCase();
            jugarOtra = respuesta.equals("s") || respuesta.equals("si");
            ronda++;
        }

        System.out.println("\n=== RESULTADO FINAL ===");
        if (dosJugadores) {
            System.out.println("Jugador 1: " + victoriasJ1 + " puntos | Jugador 2: " + victoriasJ2 + " puntos");
            if (victoriasJ1 > victoriasJ2) {
                System.out.println("¡Gana el Jugador 1!");
            } else if (victoriasJ2 > victoriasJ1) {
                System.out.println("¡Gana el Jugador 2!");
            } else {
                System.out.println("¡Empate!");
            }
        } else {
            System.out.println("Victorias: " + victoriasJ1 + " | Derrotas: " + derrotasJ1);
        }

        scanner.close();
    }

    private static boolean esPalabraValida(String palabra) {
        if (palabra.isEmpty()) {
            return false;
        }
        for (int i = 0; i < palabra.length(); i++) {
            if (!Character.isLetter(palabra.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static void limpiarPantalla() {
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
    }
}