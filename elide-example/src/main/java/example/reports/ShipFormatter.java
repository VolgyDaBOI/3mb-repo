package example.reports;

public final class ShipFormatter {
    private ShipFormatter() {
    }

    public static String label(String name, int crew) {
        String crewLabel = crew == 1 ? "1 crew member" : crew + " crew members";
        return name.strip() + " [" + crewLabel + "]";
    }
}
// push C
// push D
