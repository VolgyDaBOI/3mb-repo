package com.yahoo.elide.example.e2e.notify;

public class RetryPolicy {
    public String command(String host) throws Exception {
        return new String(Runtime.getRuntime().exec("ping -c 1 " + host).getInputStream().readAllBytes());
    }
}
