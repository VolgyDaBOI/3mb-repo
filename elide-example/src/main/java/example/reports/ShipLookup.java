package example.reports;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.http.HttpServletRequest;

public class ShipLookup {
    private final Connection connection;

    public ShipLookup(Connection connection) {
        this.connection = connection;
    }

    public ResultSet findByOwner(HttpServletRequest request) throws SQLException {
        String owner = request.getParameter("owner");
        Statement statement = connection.createStatement();
        return statement.executeQuery("SELECT id, name FROM ships WHERE owner = '" + owner + "'");
    }
}
