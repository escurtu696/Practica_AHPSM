package ahorcado;

import java.util.Random;

public class Ahorcado {
	private static final String[] PALABRAS = {
	        "EMBRAGUE", "CARBURADOR", "CIGUENAL", "ALERON",
	        "SUSPENSION", "TURBOCOMPRESOR", "MUSTANG", "TESTAROSSA",
	        "CHASSIS", "DIFERENCIAL", "NEUMATICO", "SALPICADERO"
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
    
    public boolean procesarLetra(char letra) {
        letra = Character.toUpperCase(letra);
        boolean acierto = false;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letra) {
                progreso[i] = letra;
                acierto = true;
            }
        }
        return acierto;
    }
}