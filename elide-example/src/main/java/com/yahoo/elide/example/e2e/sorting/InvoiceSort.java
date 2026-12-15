package com.yahoo.elide.example.e2e.sorting;

public enum InvoiceSort {
    NEWEST("created_at DESC"),
    OLDEST("created_at ASC"),
    LARGEST("amount DESC");

    private final String clause;

    InvoiceSort(String clause) {
        this.clause = clause;
    }

    public String clause() {
        return clause;
    }
}
