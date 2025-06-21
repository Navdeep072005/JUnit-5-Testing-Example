# JUnit 5 Testing Example

This project demonstrates how to use JUnit 5 to test a Calculator class.

## Table of Contents
- [Project Structure](#project-structure)
- [Test Results](#test-results)
- [Prerequisites](#prerequisites)
- [Step-by-Step Instructions to Run Tests](#step-by-step-instructions-to-run-tests)
- [Understanding the Test Output](#understanding-the-test-output)
- [What the Tests Do](#what-the-tests-do)
- [JUnit 5 Assertions Used](#junit-5-assertions-used)
- [Troubleshooting](#troubleshooting)

## Project Structure
```
java_assertions/
├── pom.xml                    # Maven configuration
├── src/
│   ├── main/java/
│   │   └── Calculator.java    # Main Calculator class
│   └── test/java/
│       └── CalculatorTest.java # JUnit 5 tests
└── README.md
```

## Test Results

Here's what the test output looks like when you run the tests:

![JUnit Test Results](jUnit_test_result.png)

## Prerequisites

1. **Java JDK 11 or higher** - Make sure you have Java installed
2. **Maven** - For dependency management and running tests

### Check if you have Java installed:
```bash
java -version
```

### Check if you have Maven installed:
```bash
mvn -version
```

If you don't have Maven installed, you can install it with:
- **macOS**: `brew install maven`
- **Ubuntu/Debian**: `sudo apt install maven`
- **Windows**: Download from https://maven.apache.org/download.cgi

## Step-by-Step Instructions to Run Tests

### Step 1: Navigate to the project directory
```bash
cd /java_assertions
```

### Step 2: Compile the project
```bash
mvn compile
```

### Step 3: Run the tests
```bash
mvn test
```

### Step 4: View detailed test results
```bash
mvn test -Dtest=CalculatorTest
```

### Run tests and generate a report:
```bash
mvn test jacoco:report
```

## Understanding the Test Output

When you run `mvn test`, you should see output like:
```
[INFO] Running CalculatorTest
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0
```

## What the Tests Do

1. **testAddition()**: Tests that 2 + 3 = 5 and verifies the result is positive
2. **testMultipleThings()**: Tests multiple calculator operations at once using `assertAll()`

## JUnit 5 Assertions Used

- `assertEquals(expected, actual, message)`: Checks if two values are equal
- `assertTrue(condition, message)`: Checks if a condition is true
- `assertAll(groupName, ...)`: Groups multiple assertions together

## Troubleshooting

### If you get "command not found: mvn":
Install Maven first (see prerequisites above)

### If you get compilation errors:
Make sure you have Java 11+ installed and the JAVA_HOME environment variable is set correctly.

### If tests fail:
Check the error messages in the test output to understand what went wrong. 