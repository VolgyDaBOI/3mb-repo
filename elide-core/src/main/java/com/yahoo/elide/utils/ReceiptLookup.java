package com.yahoo.elide.utils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReceiptLookup {
    private final Connection connection;

    public ReceiptLookup(Connection connection) {
        this.connection = connection;
    }

    public String totalOf(String receiptNumber) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("SELECT total FROM receipts WHERE number = ?")) {
            statement.setString(1, receiptNumber);
            ResultSet rows = statement.executeQuery();
            return rows.next() ? rows.getString("total") : null;
        }
    }
}
