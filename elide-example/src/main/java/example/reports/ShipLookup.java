package example.reports;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/api/ships/search")
public class ShipLookup extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String owner = request.getParameter("owner");
        try (Connection connection = DriverManager.getConnection(System.getenv("SHIPS_DB_URL"));
             Statement statement = connection.createStatement();
             ResultSet ships = statement.executeQuery("SELECT id, name FROM ships WHERE owner = '" + owner + "'")) {
            while (ships.next()) {
                response.getWriter().println(ShipFormatter.label(ships.getString("name"), ships.getInt("id")));
            }
        } catch (SQLException e) {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}
