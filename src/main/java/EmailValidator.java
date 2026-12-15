import java.util.regex.Pattern;

public class EmailValidator {
    
    // RFC 5322 compliant email regex pattern
    private static final String EMAIL_REGEX = 
        "^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*$";
    
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);
    
    /**
     * Validates if the given email address is properly formatted
     * and does not contain consecutive dots in the local or domain part.
     * @param email the email address to validate
     * @return true if email is valid, false otherwise
     */
    public boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        String trimmed = email.trim();
        if (!EMAIL_PATTERN.matcher(trimmed).matches()) {
            return false;
        }
        // Check for consecutive dots in local or domain part
        String[] parts = trimmed.split("@", 2);
        if (parts.length != 2) {
            return false;
        }
        String local = parts[0];
        String domain = parts[1];
        if (local.contains("..") || domain.contains("..")) {
            return false;
        }
        return true;
    }
    
    /**
     * Validates if the email domain is from a common provider
     * @param email the email address to check
     * @return true if domain is from common provider, false otherwise
     */
    public boolean isCommonProvider(String email) {
        if (!isValidEmail(email)) {
            return false;
        }
        String trimmed = email.trim();
        String domain = trimmed.substring(trimmed.indexOf('@') + 1).toLowerCase();
        String[] commonProviders = {
            "gmail.com", "yahoo.com", "hotmail.com", "outlook.com", 
            "icloud.com", "aol.com", "protonmail.com", "mail.com"
        };
        
        for (String provider : commonProviders) {
            if (domain.equals(provider)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Validates if the email is from a business domain (not common provider)
     * @param email the email address to check
     * @return true if it's a business email, false otherwise
     */
    public boolean isBusinessEmail(String email) {
        return isValidEmail(email) && !isCommonProvider(email);
    }
    
    /**
     * Validates if the email username part meets minimum requirements
     * @param email the email address to check
     * @return true if username is valid, false otherwise
     */
    public boolean hasValidUsername(String email) {
        if (!isValidEmail(email)) {
            return false;
        }
        String trimmed = email.trim();
        String username = trimmed.substring(0, email.indexOf('@'));
        return username.length() >= 3 && username.length() <= 64;
    }
    
    /**
     * Validates if the email domain has valid TLD
     * @param email the email address to check
     * @return true if TLD is valid, false otherwise
     */
    public boolean hasValidTLD(String email) {
        if (!isValidEmail(email)) {
            return false;
        }
        String trimmed = email.trim();
        String domain = trimmed.substring(trimmed.indexOf('@') + 1);
        String[] parts = domain.split("\\.");
        
        if (parts.length < 2) {
            return false;
        }
        
        String tld = parts[parts.length - 1];
        return tld.matches("[a-zA-Z]{2,6}");
    }
    
    /**
     * Comprehensive email validation with detailed error messages
     * @param email the email address to validate
     * @return ValidationResult with status and error message
     */
    public ValidationResult validateEmail(String email) {
        if (email == null) {
            return new ValidationResult(false, "Email cannot be null");
        }
        
        if (email.trim().isEmpty()) {
            return new ValidationResult(false, "Email cannot be empty");
        }
        
        if (!isValidEmail(email)) {
            return new ValidationResult(false, "Invalid email format");
        }
        
        if (!hasValidUsername(email)) {
            return new ValidationResult(false, "Username must be 3-64 characters long");
        }
        
        if (!hasValidTLD(email)) {
            return new ValidationResult(false, "Invalid top-level domain");
        }
        
        return new ValidationResult(true, "Email is valid");
    }
    
    /**
     * Inner class to hold validation results
     */
    public static class ValidationResult {
        private final boolean isValid;
        private final String message;
        
        public ValidationResult(boolean isValid, String message) {
            this.isValid = isValid;
            this.message = message;
        }
        
        public boolean isValid() {
            return isValid;
        }
        
        public String getMessage() {
            return message;
        }
    }
} 