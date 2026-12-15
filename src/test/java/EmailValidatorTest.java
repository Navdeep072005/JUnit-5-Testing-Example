import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class EmailValidatorTest {
    
    private EmailValidator validator;
    
    @BeforeEach
    public void setUp() {
        validator = new EmailValidator();
    }
    
    @Test
    public void testValidEmailAddresses() {
        // Test various valid email formats
        assertAll("valid emails",
            () -> assertTrue(validator.isValidEmail("user@example.com"), "Basic email should be valid"),
            () -> assertTrue(validator.isValidEmail("user.name@example.com"), "Email with dot should be valid"),
            () -> assertTrue(validator.isValidEmail("user+tag@example.com"), "Email with plus should be valid"),
            () -> assertTrue(validator.isValidEmail("user@example.co.uk"), "Email with multiple TLDs should be valid"),
            () -> assertTrue(validator.isValidEmail("123@example.com"), "Email with numbers should be valid"),
            () -> assertTrue(validator.isValidEmail("user-name@example.com"), "Email with hyphen should be valid")
        );
    }

    @Test
    public void testInvalidEmailAddresses() {
        // Test various invalid email formats
        assertAll("invalid emails",
            () -> assertFalse(validator.isValidEmail(""), "Empty email should be invalid"),
            () -> assertFalse(validator.isValidEmail("   "), "Whitespace email should be invalid"),
            () -> assertFalse(validator.isValidEmail(null), "Null email should be invalid"),
            () -> assertFalse(validator.isValidEmail("user@"), "Email without domain should be invalid"),
            () -> assertFalse(validator.isValidEmail("@example.com"), "Email without username should be invalid"),
            () -> assertFalse(validator.isValidEmail("user@.com"), "Email with empty domain should be invalid"),
            () -> assertFalse(validator.isValidEmail("user..name@example.com"), "Email with consecutive dots should be invalid"),
            () -> assertFalse(validator.isValidEmail("user@example..com"), "Email with consecutive dots in domain should be invalid")
        );
    }
    
    @Test
    public void testCommonProviderDetection() {
        // Test common email providers
        assertAll("common providers",
            () -> assertTrue(validator.isCommonProvider("user@gmail.com"), "Gmail should be detected as common provider"),
            () -> assertTrue(validator.isCommonProvider("user@yahoo.com"), "Yahoo should be detected as common provider"),
            () -> assertTrue(validator.isCommonProvider("user@hotmail.com"), "Hotmail should be detected as common provider"),
            () -> assertTrue(validator.isCommonProvider("user@outlook.com"), "Outlook should be detected as common provider"),
            () -> assertTrue(validator.isCommonProvider("user@icloud.com"), "iCloud should be detected as common provider"),
            () -> assertFalse(validator.isCommonProvider("user@company.com"), "Business email should not be common provider"),
            () -> assertFalse(validator.isCommonProvider("invalid-email"), "Invalid email should not be common provider"),
                () ->assertTrue(validator.isCommonProvider("  USER@GMAIL.COM  "),"True")
        );
    }
    
    @Test
    public void testBusinessEmailDetection() {
        // Test business email detection
        assertAll("business emails",
            () -> assertTrue(validator.isBusinessEmail("user@company.com"), "Company email should be business email"),
            () -> assertTrue(validator.isBusinessEmail("user@startup.co"), "Startup email should be business email"),
            () -> assertTrue(validator.isBusinessEmail("user@organization.org"), "Organization email should be business email"),
            () -> assertFalse(validator.isBusinessEmail("user@gmail.com"), "Gmail should not be business email"),
            () -> assertFalse(validator.isBusinessEmail("user@yahoo.com"), "Yahoo should not be business email"),
            () -> assertFalse(validator.isBusinessEmail("invalid-email"), "Invalid email should not be business email"),
                () -> assertTrue(validator.isBusinessEmail("mario@azienda.it"),"True"),
                () -> assertFalse(validator.isBusinessEmail("mario@gmail.com"),"False")
        );
    }
    
    @Test
    public void testUsernameValidation() {
        // Test username length requirements
        assertAll("username validation",
            () -> assertTrue(validator.hasValidUsername("abc@example.com"), "3-character username should be valid"),
            () -> assertTrue(validator.hasValidUsername("user@example.com"), "4-character username should be valid"),
            () -> assertTrue(validator.hasValidUsername("verylongusername@example.com"), "Long username should be valid"),
            () -> assertFalse(validator.hasValidUsername("ab@example.com"), "2-character username should be invalid"),
            () -> assertFalse(validator.hasValidUsername("a@example.com"), "1-character username should be invalid"),
            () -> assertFalse(validator.hasValidUsername("invalid-email"), "Invalid email should have invalid username")
        );
    }
    
    @Test
    public void testTLDValidation() {
        // Test top-level domain validation
        assertAll("TLD validation",
            () -> assertTrue(validator.hasValidTLD("user@example.com"), ".com TLD should be valid"),
            () -> assertTrue(validator.hasValidTLD("user@example.co.uk"), ".uk TLD should be valid"),
            () -> assertTrue(validator.hasValidTLD("user@example.org"), ".org TLD should be valid"),
            () -> assertTrue(validator.hasValidTLD("user@example.io"), ".io TLD should be valid"),
            () -> assertFalse(validator.hasValidTLD("user@example.c"), "1-character TLD should be invalid"),
            () -> assertFalse(validator.hasValidTLD("user@example.verylongtld"), "Very long TLD should be invalid"),
            () -> assertFalse(validator.hasValidTLD("user@example"), "No TLD should be invalid"),
            () -> assertFalse(validator.hasValidTLD("invalid-email"), "Invalid email should have invalid TLD"),
                () -> assertFalse(validator.hasValidTLD("mario@dominio.123"), "false"),
                () -> assertTrue(validator.hasValidTLD("mario@dominio.it"),"true")

        );
    }
    
    @Test
    public void testComprehensiveValidation() {
        // Test the comprehensive validation method
        EmailValidator.ValidationResult result1 = validator.validateEmail("user@example.com");
        assertTrue(result1.isValid(), "Valid email should pass comprehensive validation");
        assertEquals("Email is valid", result1.getMessage(), "Valid email should have success message");
        
        EmailValidator.ValidationResult result2 = validator.validateEmail(null);
        assertFalse(result2.isValid(), "Null email should fail comprehensive validation");
        assertEquals("Email cannot be null", result2.getMessage(), "Null email should have appropriate error message");
        
        EmailValidator.ValidationResult result3 = validator.validateEmail("");
        assertFalse(result3.isValid(), "Empty email should fail comprehensive validation");
        assertEquals("Email cannot be empty", result3.getMessage(), "Empty email should have appropriate error message");
        
        EmailValidator.ValidationResult result4 = validator.validateEmail("ab@example.com");
        assertFalse(result4.isValid(), "Email with short username should fail comprehensive validation");
        assertEquals("Username must be 3-64 characters long", result4.getMessage(), "Short username should have appropriate error message");
    }
    
    @Test
    public void testEdgeCases() {
        // Test edge cases and boundary conditions
        assertAll("edge cases",
            () -> assertTrue(validator.isValidEmail("a@b.c"), "Minimal valid email should work"),
            () -> assertTrue(validator.isValidEmail("user+tag@example.com"), "Email with plus sign should work"),
            () -> assertTrue(validator.isValidEmail("user.name@example.com"), "Email with dot in username should work"),
            () -> assertTrue(validator.isValidEmail("user-name@example.com"), "Email with hyphen should work"),
            () -> assertTrue(validator.isValidEmail("user_name@example.com"), "Email with underscore should work"),
            () -> assertFalse(validator.isValidEmail("user name@example.com"), "Email with space should be invalid"),
            () -> assertFalse(validator.isValidEmail("user@example..com"), "Email with consecutive dots should be invalid"),
            () -> assertFalse(validator.isValidEmail("user@.example.com"), "Email with leading dot in domain should be invalid")
        );
    }
    
    @Test
    public void testMultipleValidationsAtOnce() {
        // Test multiple validation methods on the same email
        String validEmail = "john.doe@company.com";
        
        assertAll("multiple validations",
            () -> assertTrue(validator.isValidEmail(validEmail), "Email should be valid"),
            () -> assertTrue(validator.isBusinessEmail(validEmail), "Company email should be business email"),
            () -> assertFalse(validator.isCommonProvider(validEmail), "Company email should not be common provider"),
            () -> assertTrue(validator.hasValidUsername(validEmail), "Username should be valid"),
            () -> assertTrue(validator.hasValidTLD(validEmail), "TLD should be valid")
        );
    }
} 