# JUnit 5 Email Validation Testing Example

This project demonstrates how to use JUnit 5 to test complex validation logic with comprehensive email validation.

## Table of Contents
- [Project Structure](#project-structure)
- [Test Results](#test-results)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Step-by-Step Instructions to Run Tests](#step-by-step-instructions-to-run-tests)
- [Understanding the Test Output](#understanding-the-test-output)
- [What the Tests Do](#what-the-tests-do)
- [JUnit 5 Assertions Used](#junit-5-assertions-used)
- [Email Validation Testing](#email-validation-testing)
- [Troubleshooting](#troubleshooting)

## Project Structure
```
java_assertions/
├── pom.xml                    # Maven configuration
├── src/
│   ├── main/java/
│   │   └── EmailValidator.java # Email validation utility
│   └── test/java/
│       └── EmailValidatorTest.java # Comprehensive email validation tests
└── README.md
```

## Test Results

Here's what the test output looks like when you run the tests:

![JUnit Test Results](jUnit_test_result.png)

## Prerequisites

1. **Java JDK 11 or higher** - Make sure you have Java installed
   - **Tested with**: Java 23.0.2
   - **Minimum required**: Java 11
2. **Maven** - For dependency management and running tests
   - **Tested with**: Maven 3.9.10
   - **Minimum required**: Maven 3.6+
3. **JUnit 5 dependency** - Testing framework
   - **Tested with**: JUnit Jupiter 5.9.2
4. **Git** - For cloning the repository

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

## Getting Started

### Clone the Repository
To get started quickly with the complete project:


# Clone the repository
```bash
git clone https://github.com/proGabby/JUnit-5-Testing-Example
cd java_assertions
```

# Verify prerequisites
```bash
java -version && mvn -version
```

### Compile the project
```bash
mvn compile
```

### Run the tests
```bash
mvn test
```

### View detailed test results
```bash
mvn test -Dtest=EmailValidatorTest
```

## Alternative Ways to Run Tests

### Run a specific test method:
```bash
mvn test -Dtest="EmailValidatorTest#testValidEmailAddresses"
```

### Run tests with verbose output:
```bash
mvn test -Dtest=EmailValidatorTest -Dsurefire.useFile=false
```

### Run tests and generate a report:
```bash
mvn test jacoco:report
```

## Understanding the Test Output

When you run `mvn test`, you should see output like:
```
[INFO] Running EmailValidatorTest
[INFO] Tests run: 9, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 9, Failures: 0, Errors: 0, Skipped: 0
```

## What the Tests Do

### Email Validation Tests:
1. **testValidEmailAddresses()**: Tests various valid email formats (basic, with dots, plus signs, etc.)
2. **testInvalidEmailAddresses()**: Tests invalid email formats (empty, null, malformed)
3. **testCommonProviderDetection()**: Tests detection of common email providers (Gmail, Yahoo, etc.)
4. **testBusinessEmailDetection()**: Tests identification of business vs personal emails
5. **testUsernameValidation()**: Tests username length and format requirements
6. **testTLDValidation()**: Tests top-level domain validation
7. **testComprehensiveValidation()**: Tests the complete validation method with error messages
8. **testEdgeCases()**: Tests boundary conditions and edge cases
9. **testMultipleValidationsAtOnce()**: Tests multiple validation methods on the same email

## JUnit 5 Assertions Used

- `assertEquals(expected, actual, message)`: Checks if two values are equal
- `assertTrue(condition, message)`: Checks if a condition is true
- `assertFalse(condition, message)`: Checks if a condition is false
- `assertAll(groupName, ...)`: Groups multiple assertions together

## Email Validation Testing

This project includes comprehensive email validation testing using a custom `EmailValidator` class. The tests demonstrate:

- **RFC 5322 Compliance**: Email format validation using regex patterns
- **Provider Detection**: Identifying common email providers vs business domains
- **Component Validation**: Separate validation of username, domain, and TLD
- **Error Handling**: Comprehensive error messages for different validation failures
- **Edge Cases**: Testing boundary conditions and unusual email formats

### Key Email Validation Features:
- **Format Validation**: Ensures emails follow proper RFC 5322 format
- **Provider Classification**: Distinguishes between personal and business emails
- **Component Analysis**: Validates username length, domain structure, and TLD
- **Comprehensive Results**: Returns detailed validation results with error messages

## Troubleshooting

### If you get "command not found: mvn":
Install Maven first (see prerequisites above)

### If you get compilation errors:
Make sure you have Java 11+ installed and the JAVA_HOME environment variable is set correctly.

### If tests fail:
Check the error messages in the test output to understand what went wrong. 