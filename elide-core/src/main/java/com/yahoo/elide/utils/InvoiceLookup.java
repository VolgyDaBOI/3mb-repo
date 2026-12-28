package com.yahoo.elide.utils;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class InvoiceLookup {
    private final Connection connection;

    public InvoiceLookup(Connection connection) {
        this.connection = connection;
    }

    public String totalOf(String invoiceNumber) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            ResultSet rows = statement.executeQuery("SELECT total FROM invoices WHERE number = '" + invoiceNumber + "'");
            return rows.next() ? rows.getString("total") : null;
        }
    }
}
