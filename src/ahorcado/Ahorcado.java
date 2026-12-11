package ahorcado;

import java.util.Random;

public class Ahorcado {
	private static final String[] PALABRAS = {
	        "EMBRAGUE", "CARBURADOR", "CIGUENAL", "ALERON",
	        "SUSPENSION", "TURBOCOMPRESOR", "MUSTANG", "TESTAROSSA",
	        "CHASSIS", "DIFERENCIAL", "NEUMATICO", "SALPICADERO"
	    };

	public static final int MAX_FALLOS = 6;

    private static final String[] DIBUJOS = {
        "  +---+\n  |   |\n      |\n      |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n      |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n  |   |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|   |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n      |\n=========",
        "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n      |\n========="
    };

    private String palabraSecreta;
    private char[] progreso;
    private int fallos;

    public Ahorcado() {
        Random random = new Random();
        this.palabraSecreta = PALABRAS[random.nextInt(PALABRAS.length)];
        this.progreso = new char[palabraSecreta.length()];
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }
        this.fallos = 0;
    }

    public boolean procesarLetra(char letra) {
        letra = Character.toUpperCase(letra);
        boolean acierto = false;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letra) {
                progreso[i] = letra;
                acierto = true;
            }
        }
        if (!acierto) {
            fallos++;
        }
        return acierto;
    }

    public boolean haGanado() {
        for (char c : progreso) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }

    public boolean haPerdido() {
        return fallos >= MAX_FALLOS;
    }

    public String obtenerDibujo() {
        return DIBUJOS[Math.min(fallos, MAX_FALLOS)];
    }

    public String obtenerProgresoFormateado() {
        StringBuilder sb = new StringBuilder();
        for (char c : progreso) {
            sb.append(c).append(' ');
        }
        return sb.toString().trim();
    }

    public int getFallos() {
        return fallos;
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }
}