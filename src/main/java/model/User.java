package model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class User {

    private Long userId;

    @NotBlank(message = "First name cannot be Null")
    private String firstName;

    @NotBlank(message = "Last name cannot be Null")
    private String lastName;

    @Email(message = "Email validation is failed")
    private String email;
}
