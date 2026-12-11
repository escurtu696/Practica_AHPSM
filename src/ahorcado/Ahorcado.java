package ahorcado;

import java.util.Random;

public class Ahorcado {
    private static final String[] PALABRAS = {
        "ORDENADOR", "COMPILADOR", "ALGORITMO", "PROGRAMACION",
        "VARIABLE", "HERENCIA", "INTERFAZ", "DEPURACION"
    };

    private String palabraSecreta;
    private char[] progreso;

    public Ahorcado() {
        Random random = new Random();
        this.palabraSecreta = PALABRAS[random.nextInt(PALABRAS.length)];
        this.progreso = new char[palabraSecreta.length()];
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }
    }

    public String obtenerProgresoFormateado() {
        StringBuilder sb = new StringBuilder();
        for (char c : progreso) {
            sb.append(c).append(' ');
        }
        return sb.toString().trim();
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }
}