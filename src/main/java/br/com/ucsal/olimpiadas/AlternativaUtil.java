package br.com.ucsal.olimpiadas;

public class AlternativaUtil {

    private AlternativaUtil() {}

    public static char normalizar(char c) {
        char up = Character.toUpperCase(c);
        if (up < 'A' || up > 'E') {
            throw new IllegalArgumentException("Alternativa deve estar entre A e E.");
        }
        return up;
    }
}