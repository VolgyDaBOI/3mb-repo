package com.yahoo.elide.utils;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ReceiptLookup {
    private final Connection connection;

    public ReceiptLookup(Connection connection) {
        this.connection = connection;
    }

    public String totalOf(String receiptNumber) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            ResultSet rows = statement.executeQuery("SELECT total FROM receipts WHERE number = '" + receiptNumber + "'");
            return rows.next() ? rows.getString("total") : null;
        }
    }
}
