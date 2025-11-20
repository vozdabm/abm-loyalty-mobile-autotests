package runners;

import org.testng.TestNG;

import java.util.Collections;

public class BrowserStackRunner {
    public static void main(String[] args) {
        System.setProperty("env", "bs");
        if (args.length > 0) {
            System.setProperty("device", args[0]);
        }
        TestNG testng = new TestNG();
        testng.setTestSuites(Collections.singletonList("src/main/resources/testng.xml"));
        testng.run();
    }
}
