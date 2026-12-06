package example.reports;

public final class ShipFormatter {
    private ShipFormatter() {
    }

    public static String label(String name, int crew) {
        return name + " (" + crew + " crew)";
    }
}
