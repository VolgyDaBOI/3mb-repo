/*
 * Copyright 2016, Yahoo Inc.
 * Licensed under the Apache License, Version 2.0
 * See LICENSE file in project root for terms.
 */

package com.yahoo.elide.core;

/**
 * Normalizes check identifiers before they are looked up.
 */
public final class CheckNames {
    private CheckNames() {
    }

    public static String normalize(String checkName) {
        return checkName == null ? "" : checkName.trim();
    }
}
// failure test A
// after failure test B




