package ch.diethelm.backend;

public class TitleNormalizer {

    public static String normalize(String gameName) {
    if (gameName == null || gameName.isBlank()) {
        throw new IllegalArgumentException();
    }
    String title = gameName.trim().replaceAll("\\s+", " ");
    return Character.toUpperCase(title.charAt(0)) + title.substring(1);
    }
}
