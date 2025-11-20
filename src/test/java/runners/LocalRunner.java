package runners;

import org.testng.TestNG;

import java.util.Collections;

public class LocalRunner {
    public static void main(String[] args) {
        System.setProperty("env", "local");
        TestNG testng = new TestNG();
        testng.setTestSuites(Collections.singletonList("src/main/resources/testng.xml"));
        testng.run();
    }
}
