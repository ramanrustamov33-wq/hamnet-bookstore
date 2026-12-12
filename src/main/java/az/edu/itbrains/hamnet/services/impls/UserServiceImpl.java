package az.edu.itbrains.hamnet.services.impls;

import az.edu.itbrains.hamnet.dtos.auth.RegisterDto;
import az.edu.itbrains.hamnet.models.User;
import az.edu.itbrains.hamnet.repositories.UserRepository;
import az.edu.itbrains.hamnet.services.EmailService;
import az.edu.itbrains.hamnet.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    @Override
    public void register(RegisterDto registerDto) {
        User user = new User();

        String encodedPassword = passwordEncoder.encode(registerDto.getPassword());
        String token = UUID.randomUUID().toString();

        user.setEmail(registerDto.getEmail());
        user.setPassword(encodedPassword);
        user.setFirstname(registerDto.getFirstName());
        user.setLastname(registerDto.getLastName());
        user.setEnabled(false);
        user.setAccountNonExpired(true);
        user.setAccountNonLocked(true);
        user.setCredentialsNonExpired(true);
        user.setConfirmationToken(token);

        userRepository.save(user);

        emailService.getConfirmationEmail(token, user.getEmail());
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
