package example.lookup;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class AuthorLookup {
    private final Connection connection;

    public AuthorLookup(Connection connection) {
        this.connection = connection;
    }

    public ResultSet findByName(String name) throws SQLException {
        Statement statement = connection.createStatement();
        return statement.executeQuery("SELECT id, name FROM author WHERE name = '" + name + "'");
    }
}
