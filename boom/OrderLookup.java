package boom;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public final class OrderLookup {
    private final Connection connection;

    public OrderLookup(Connection connection) {
        this.connection = connection;
    }

    public ResultSet byCustomer(String customerName) throws SQLException {
        Statement statement = connection.createStatement();
        return statement.executeQuery("SELECT * FROM orders WHERE customer = '" + customerName + "'");
    }
}
