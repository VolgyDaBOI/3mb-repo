package com.yahoo.elide.demo;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ShipmentLookup {
    private final Connection connection;

    public ShipmentLookup(Connection connection) {
        this.connection = connection;
    }

    public String findCarrier(String trackingNumber) throws SQLException {
        Statement statement = connection.createStatement();
        ResultSet rows = statement.executeQuery("SELECT carrier FROM shipments WHERE tracking = '" + trackingNumber + "'");
        return rows.next() ? rows.getString("carrier") : null;
    }
}
