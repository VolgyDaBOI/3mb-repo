package com.example.ships;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

public class ShipSearchServlet extends HttpServlet {
    private final DataSource dataSource;

    public ShipSearchServlet(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String owner = request.getParameter("owner");
        String query = "SELECT id, name, owner, cargo_manifest FROM ships WHERE owner = '" + owner + "'";
        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement();
             ResultSet rows = statement.executeQuery(query)) {
            response.setContentType("text/plain");
            while (rows.next()) {
                response.getWriter().println(rows.getString("id") + " " + rows.getString("name") + " " + rows.getString("cargo_manifest"));
            }
        } catch (SQLException e) {
            response.sendError(500, e.getMessage());
        }
    }
}
