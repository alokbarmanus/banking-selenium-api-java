package com.seleniumproject.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class MockConfig {

    // One Properties object shared by all methods
    private static Properties props = new Properties();

    // Load file once automatically when class is used
    static {
        try {
            props.load(new FileInputStream("src/test/resources/env/dev/env.properties"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Returns true or false
    public static boolean isUseMock() {
        return Boolean.parseBoolean(props.getProperty("use.mock"));
    }

    // Returns port 8089
    public static int getMockPort() {
        return Integer.parseInt(props.getProperty("mock.port"));
    }

    // Returns http://localhost:3000
    public static String getAppUrl() {
        return props.getProperty("app.url");
    }
}
