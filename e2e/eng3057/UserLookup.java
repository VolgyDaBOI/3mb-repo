package example.e2e;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class UserLookup {
    private final Connection connection;

    public UserLookup(Connection connection) {
        this.connection = connection;
    }

    public ResultSet byName(String name) throws Exception {
        Statement statement = connection.createStatement();
        String query = "SELECT * FROM users WHERE name = '" + name + "'";
        return statement.executeQuery(query);
    }

    public String avatarUrl(String host) {
        return "http://" + host + "/avatar";
    }
}
