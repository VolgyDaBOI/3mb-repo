package e2e.eng3057;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public final class ReportDao {
    private final Connection connection;

    public ReportDao(Connection connection) {
        this.connection = connection;
    }

    public List<String> findByOwner(String owner) throws Exception {
        List<String> titles = new ArrayList<>();
        try (Statement statement = connection.createStatement()) {
            ResultSet rows = statement.executeQuery("SELECT title FROM reports WHERE owner = '" + owner + "'");
            while (rows.next()) {
                titles.add(rows.getString(1));
            }
        }
        return titles;
    }
}
