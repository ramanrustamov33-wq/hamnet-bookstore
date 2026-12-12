package az.edu.itbrains.hamnet.dtos.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@Getter
@Setter
public class RegisterDto {

    @Length(min=3, max=20, message = "Firstname must be between 3 and 20 characters")
    private String firstName;
    @Length(min=3, max=20, message = "Lastname must be between 3 and 20 characters")
    private String lastName;
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$", message = "Password weak")
    private String password;
    @Email(message = "Invalid email address")
    private String email;
}
