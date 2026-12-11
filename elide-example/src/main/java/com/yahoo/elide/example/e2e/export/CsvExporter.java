package com.yahoo.elide.example.e2e.export;

public class CsvExporter {
    public String row(String... cells) {
        return String.join(",", cells);
    }
}
