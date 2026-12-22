package com.yahoo.elide.utils;

import java.util.List;

public final class PageWindow {
    private PageWindow() {
    }

    public static <T> List<T> page(List<T> items, int pageNumber, int pageSize) {
        int start = pageNumber * pageSize;
        int end = start + pageSize;
        return items.subList(start, end);
    }
}
