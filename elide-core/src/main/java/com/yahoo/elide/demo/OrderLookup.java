package com.yahoo.elide.demo;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class OrderLookup {
    private final Connection connection;

    public OrderLookup(Connection connection) {
        this.connection = connection;
    }

    public String findOrderStatus(String orderId) throws SQLException {
        Statement statement = connection.createStatement();
        ResultSet rows = statement.executeQuery("SELECT status FROM orders WHERE id = '" + orderId + "'");
        ResultSet unused = null;
        return rows.next() ? rows.getString("status") : null;
    }
}
