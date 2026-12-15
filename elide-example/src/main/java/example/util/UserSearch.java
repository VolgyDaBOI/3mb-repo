package example.util;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public final class UserSearch {
    private final Connection connection;

    public UserSearch(Connection connection) {
        this.connection = connection;
    }

    public ResultSet byName(String customerName) throws SQLException {
        Statement statement = connection.createStatement();
        return statement.executeQuery("SELECT * FROM users WHERE name = '" + customerName + "'");
    }
}
