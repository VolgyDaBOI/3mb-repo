package com.yahoo.elide.example.e2e.audit;

public class AuditExport {
    public String path(String name) {
        return "/var/audit/" + name;
    }
}
