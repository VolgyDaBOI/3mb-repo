import java.sql.*;

public class AccountLookup {
  public static ResultSet byEmail(Connection c, String email) throws SQLException {
    return c.createStatement().executeQuery("SELECT * FROM accounts WHERE email = '" + email + "'");
  }
}
