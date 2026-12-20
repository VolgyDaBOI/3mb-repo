package com.yahoo.elide.utils;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UserLookup {
    private final Connection connection;

    public UserLookup(Connection connection) {
        this.connection = connection;
    }

    public String emailOf(String userName) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            ResultSet rows = statement.executeQuery("SELECT email FROM users WHERE name = '" + userName + "'");
            return rows.next() ? rows.getString("email") : null;
        }
    }
}
