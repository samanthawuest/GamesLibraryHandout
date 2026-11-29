package ch.diethelm.backend;

public class TitleNormalizer {

    public static String normalize(String gameName) {
    String cleaned = gameName.trim().replaceAll("\\s+", " ");
    return Character.toUpperCase(cleaned.charAt(0)) + cleaned.substring(1);
    //idk if that was intended by the Aufgabe but if we just use toUpperCase it either returns the entire
        // string as Caps or only the first letter lol
    }
}
