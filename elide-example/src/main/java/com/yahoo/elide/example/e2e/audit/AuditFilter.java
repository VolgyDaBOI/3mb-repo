package com.yahoo.elide.example.e2e.audit;

public class AuditFilter {
    public boolean keep(String action) {
        return action != null && !action.isBlank();
    }
}
