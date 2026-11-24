package ch.diethelm.backend;

public class TitleNormalizer {

    public static String normalize(String gameName) {
        return gameName.trim();
    }

    public static String spaces(String gameName) { return gameName.replaceAll("\\s+", " "); }


    public static String firstLetter(String zelda) {
        return null;
    }
}
