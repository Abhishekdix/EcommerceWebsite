package constants;

public enum ValidationPatterns {

    ALPHA_NUMERIC("[a-zA-Z0-9]"),

    PASSWORD_PATTERN("[a-zA-A0-9#$*]");

    private String validationPattern;

    ValidationPatterns(String validationPattern){
        this.validationPattern = validationPattern;
    }

    public String getValidationPattern() {
        return validationPattern;
    }
}
