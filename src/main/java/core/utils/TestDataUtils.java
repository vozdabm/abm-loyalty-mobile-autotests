package core.utils;

import testdata.TestData;

public class TestDataUtils {
    private TestDataUtils() {
    }

    public static String getPhone() {
        return System.getProperty("phone", TestData.PHONE);
    }

    public static String getPassword() {
        return System.getProperty("password", TestData.PASSWORD);
    }
}
