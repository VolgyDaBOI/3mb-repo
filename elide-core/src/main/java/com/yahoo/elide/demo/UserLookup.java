package com.yahoo.elide.demo;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UserLookup {
    private final Connection connection;

    public UserLookup(Connection connection) {
        this.connection = connection;
    }

    public String findEmail(String username) throws SQLException {
        Statement statement = connection.createStatement();
        ResultSet rows = statement.executeQuery("SELECT email FROM users WHERE username = '" + username + "'");
        return rows.next() ? rows.getString("email") : null;
    }
}
