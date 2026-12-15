package com.yahoo.elide.example.e2e.reports;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.http.HttpServletRequest;

public class ReportController {
    private final Connection db;

    public ReportController(Connection db) {
        this.db = db;
    }

    public ResultSet customerReport(HttpServletRequest request) throws Exception {
        String customer = request.getParameter("customer");
        Statement statement = db.createStatement();
        return statement.executeQuery("SELECT * FROM invoices WHERE customer_name = '" + customer + "'");
    }
}
