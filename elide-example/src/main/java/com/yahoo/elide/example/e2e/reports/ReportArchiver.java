package com.yahoo.elide.example.e2e.reports;

import java.util.Map;

public class ReportArchiver {
    private static final Map<String, String> FORMATS = Map.of("daily", "tar -czf /var/reports/daily.tgz /var/reports/daily",
            "weekly", "tar -czf /var/reports/weekly.tgz /var/reports/weekly");

    public int archive(String period) throws Exception {
        String command = FORMATS.get(period);
        if (command == null) {
            throw new IllegalArgumentException("Unknown period");
        }
        return Runtime.getRuntime().exec(command.split(" ")).waitFor();
    }
}
