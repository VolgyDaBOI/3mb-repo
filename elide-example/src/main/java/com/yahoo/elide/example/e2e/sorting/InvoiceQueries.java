package com.yahoo.elide.example.e2e.sorting;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class InvoiceQueries {
    private final Connection db;

    public InvoiceQueries(Connection db) {
        this.db = db;
    }

    public ResultSet list(String tenantId, String sortParam) throws Exception {
        InvoiceSort sort = InvoiceSort.valueOf(sortParam.toUpperCase());
        String sql = "SELECT * FROM invoices WHERE tenant_id = ? ORDER BY " + sort.clause();
        PreparedStatement statement = db.prepareStatement(sql);
        statement.setString(1, tenantId);
        return statement.executeQuery();
    }
}
