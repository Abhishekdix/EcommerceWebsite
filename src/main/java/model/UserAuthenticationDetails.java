package model;

import constants.ValidationPatterns;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class UserAuthenticationDetails {

    @NotNull
    @Pattern(regexp = ValidationPatterns.ALPHA_NUMERIC,
            message = "login Id pattern miss match")
    @Length(min = 8, max = 30, message = "Login Id should be within Limit")
    private String login;

    @NotNull
    @Pattern(regexp = ValidationPatterns.PASSWORD_PATTERN,
            message = "Password pattern miss match")
    private String password;

}
