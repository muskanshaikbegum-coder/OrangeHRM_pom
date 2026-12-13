package com.orangehrm.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class TestData {
    private TestData() {}

    public static String uniqueSuffix() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMddHHmmss"));
    }
}
