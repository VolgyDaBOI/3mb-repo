package com.yahoo.elide.example.e2e.notify;

public class EmailTemplate {
    public String render(String name) {
        return "<p>Hello " + name + "</p>";
    }
}
