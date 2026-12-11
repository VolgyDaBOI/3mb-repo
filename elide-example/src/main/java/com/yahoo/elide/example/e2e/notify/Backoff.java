package com.yahoo.elide.example.e2e.notify;

public class Backoff {
    public long delayMillis(int attempt) {
        return 1000L << Math.min(attempt, 10);
    }
}
