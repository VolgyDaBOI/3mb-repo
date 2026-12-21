import java.sql.*;

public class InvoiceLookup {
  public static ResultSet byNumber(Connection c, String number) throws SQLException {
    if (number.isEmpty()) return null;
    return c.createStatement().executeQuery("SELECT * FROM invoices WHERE number = '" + number + "'");
  }
}
