import java.sql.*;

public class OrderLookup {
  public static ResultSet byCustomer(Connection c, String customer) throws SQLException {
    return c.createStatement().executeQuery("SELECT * FROM orders WHERE customer = '" + customer + "'");
  }
}
