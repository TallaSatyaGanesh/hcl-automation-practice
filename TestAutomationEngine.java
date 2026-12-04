// Change from branch-one


// Edited directly on GitHub website for Task 1

// Change from branch-two

import java.util.ArrayList;
import java.util.List;

// 1. Custom Exception for invalid test configuration
class InvalidTestConfigException extends Exception {
    public InvalidTestConfigException(String message) {
        super(message);
    }
}

// 2. Interface (100% Abstraction / Contract)
interface Reportable {
    void generateReport();
}

// 3. Abstract Base Class (Abstraction + Encapsulation)
abstract class TestCase implements Reportable {
    private String testId;
    private String testName;
    private int timeoutSeconds;
    private String status;

    public TestCase(String testId, String testName, int timeoutSeconds) throws InvalidTestConfigException {
        this.testId = testId;
        this.testName = testName;
        setTimeoutSeconds(timeoutSeconds);
        this.status = "NOT_RUN";
    }

    // Getters & Setters (Encapsulation)
    public String getTestId() {
        return testId;
    }

    public String getTestName() {
        return testName;
    }

    public int getTimeoutSeconds() {
        return timeoutSeconds;
    }

    public void setTimeoutSeconds(int timeoutSeconds) throws InvalidTestConfigException {
        if (timeoutSeconds <= 0) {
            throw new InvalidTestConfigException("Timeout must be greater than 0 seconds for: " + testId);
        }
        this.timeoutSeconds = timeoutSeconds;
    }

    public String getStatus() {
        return status;
    }

    protected void setStatus(String status) {
        this.status = status;
    }

    // Abstract method: each test type executes differently
    public abstract void execute();

    // Concrete shared method
    @Override
    public void generateReport() {
        System.out.println("[" + testId + "] " + testName + " | Timeout: " + timeoutSeconds + "s | Status: " + status);
    }
}

// 4. Subclass 1: UI Test Case (Inheritance + Method Overriding)
class UITestCase extends TestCase {
    private String browser;
    private String url;

    public UITestCase(String testId, String testName, int timeoutSeconds, String browser, String url)
            throws InvalidTestConfigException {
        super(testId, testName, timeoutSeconds);
        this.browser = browser;
        this.url = url;
    }

    @Override
    public void execute() {
        System.out.println("Running UI Test [" + getTestId() + "] on " + browser + " -> Navigating to " + url);
        if (url.startsWith("https://")) {
            setStatus("PASS");
        } else {
            setStatus("FAIL");
        }
    }
}

// 5. Subclass 2: API Test Case (Inheritance + Method Overriding)
class APITestCase extends TestCase {
    private String endpoint;
    private String httpMethod;
    private int expectedStatusCode;

    public APITestCase(String testId, String testName, int timeoutSeconds, String endpoint, String httpMethod, int expectedStatusCode)
            throws InvalidTestConfigException {
        super(testId, testName, timeoutSeconds);
        this.endpoint = endpoint;
        this.httpMethod = httpMethod;
        this.expectedStatusCode = expectedStatusCode;
    }

    @Override
    public void execute() {
        System.out.println("Running API Test [" + getTestId() + "] -> " + httpMethod + " " + endpoint);
        if (expectedStatusCode == 200 || expectedStatusCode == 201) {
            setStatus("PASS");
        } else {
            setStatus("FAIL");
        }
    }
}

// 6. Test Suite Manager (Compile-Time Overloading + Runtime Polymorphism)
class TestSuiteRunner {
    private String suiteName;
    private List<TestCase> testCases;

    public TestSuiteRunner(String suiteName) {
        this.suiteName = suiteName;
        this.testCases = new ArrayList<>();
    }

    // Method Overloading 1: Add a single test case
    public void addTest(TestCase testCase) {
        testCases.add(testCase);
    }

    // Method Overloading 2: Add multiple test cases at once
    public void addTest(List<TestCase> multipleTests) {
        testCases.addAll(multipleTests);
    }

    // Runtime Polymorphism: Executes UI and API tests dynamically
    public void runAll() {
        System.out.println("==========================================");
        System.out.println("Starting Test Suite: " + suiteName);
        System.out.println("==========================================");

        int passed = 0;
        int failed = 0;

        for (TestCase tc : testCases) {
            tc.execute(); // Dynamic Method Dispatch
            if ("PASS".equals(tc.getStatus())) {
                passed++;
            } else {
                failed++;
            }
        }

        System.out.println("\n--- Execution Summary Report ---");
        for (TestCase tc : testCases) {
            tc.generateReport();
        }
        System.out.println("Total: " + testCases.size() + " | Passed: " + passed + " | Failed: " + failed);
        System.out.println("==========================================");
    }
}

// 7. Main Entry Point
public class TestAutomationEngine {
    public static void main(String[] args) {
        try {
            TestSuiteRunner regressionSuite = new TestSuiteRunner("HCL E-Commerce Regression Suite");

            TestCase uiLogin = new UITestCase("UI_01", "Verify Secure Login", 30, "Chrome", "https://portal.hcltech.com");
            TestCase uiInsecure = new UITestCase("UI_02", "Verify HTTP Redirect", 15, "Edge", "http://legacy.hcltech.com");
            TestCase apiUsers = new APITestCase("API_01", "Fetch Employee List", 10, "/api/v1/employees", "GET", 200);
            TestCase apiCreate = new APITestCase("API_02", "Create Payroll Record", 10, "/api/v1/payroll", "POST", 201);

            regressionSuite.addTest(uiLogin);
            regressionSuite.addTest(uiInsecure);
            regressionSuite.addTest(List.of(apiUsers, apiCreate));

            regressionSuite.runAll();

            // Demonstrating custom exception validation
            System.out.println("\nTesting Invalid Configuration Validation:");
            TestCase invalidTest = new APITestCase("API_03", "Broken Timeout Test", -5, "/api/v1/test", "GET", 200);
            invalidTest.execute();

        } catch (InvalidTestConfigException e) {
            System.out.println("Caught Expected Validation Error -> " + e.getMessage());
        }
    }
}
// Git branch and merge practice
// Updated existing Java file
