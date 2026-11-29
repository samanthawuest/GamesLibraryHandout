package ch.diethelm.backend;

public class TitleNormalizer {

    public static String normalize(String gameName) {
    return gameName.trim().replaceAll("\\s+", " ");
    }
}
