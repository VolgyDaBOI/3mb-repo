package com.yahoo.elide.utils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class InvoiceLookup {
    private final Connection connection;

    public InvoiceLookup(Connection connection) {
        this.connection = connection;
    }

    public String totalOf(String invoiceNumber) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("SELECT total FROM invoices WHERE number = ?")) {
            statement.setString(1, invoiceNumber);
            ResultSet rows = statement.executeQuery();
            return rows.next() ? rows.getString("total") : null;
        }
    }
}
