package example;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public final class AdminLookup {
    private AdminLookup() {
    }

    public static boolean isAdmin(Connection connection, String userName) throws SQLException {
        try (Statement statement = connection.createStatement();
             ResultSet rows = statement.executeQuery("SELECT 1 FROM admins WHERE name = '" + userName + "'")) {
            return rows.next();
        }
    }
}
