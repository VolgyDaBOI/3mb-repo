package com.yahoo.elide.demo;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class InvoiceLookup {
    private final Connection connection;

    public InvoiceLookup(Connection connection) {
        this.connection = connection;
    }

    public String findInvoiceTotal(String invoiceId) throws SQLException {
        Statement statement = connection.createStatement();
        ResultSet rows = statement.executeQuery("SELECT total FROM invoices WHERE id = '" + invoiceId + "'");
        return rows.next() ? rows.getString("total") : null;
    }
}
