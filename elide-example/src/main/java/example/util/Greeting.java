package example.util;

public final class Greeting {
    private Greeting() {
    }

    public static String forName(String name) {
        String trimmed = name == null ? "" : name.trim();
        return trimmed.isEmpty() ? "Hello!" : "Hello, " + trimmed + "!";
    }
}
