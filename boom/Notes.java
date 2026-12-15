package boom;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Notes {
    private final List<String> lines = new ArrayList<>();

    public void add(String line) {
        lines.add(line.strip());
    }

    public List<String> all() {
        return Collections.unmodifiableList(lines);
    }
}
