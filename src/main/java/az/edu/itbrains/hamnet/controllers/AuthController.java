package az.edu.itbrains.hamnet.controllers;



import az.edu.itbrains.hamnet.dtos.auth.RegisterDto;
import az.edu.itbrains.hamnet.models.User;
import az.edu.itbrains.hamnet.repositories.UserRepository;
import az.edu.itbrains.hamnet.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final UserRepository userRepository;

    @GetMapping("/login")
    public String login(){
        return "auth/login";
    }

    @GetMapping("/register")
    public String register(Model model){
        model.addAttribute("registerDto", new RegisterDto());
        return "auth/register";
    }

    @PostMapping("/register")
    public String registerUser(
            @Valid RegisterDto registerDto,
            BindingResult result,
            Model model){

        if(result.hasErrors()){
            return "auth/register";
        }

        // YENİ: email artıq mövcuddursa, forma xətası kimi göstəririk
        User existingUser = userRepository.findByEmail(registerDto.getEmail());
        if (existingUser != null) {
            result.rejectValue("email", "error.email", "Bu e-poçt artıq istifadə olunur.");
            return "auth/register";
        }

        userService.register(registerDto);
        return "redirect:/login";
    }

    @GetMapping("/auth/confirm")
    public String confirmAccount(@RequestParam String token, Model model) {
        User user = userRepository.findByConfirmationToken(token);

        if (user == null) {
            model.addAttribute("errorMessage", "Təsdiq linki etibarsızdır və ya vaxtı keçib.");
            return "auth/login";
        }

        user.setEnabled(true);
        user.setConfirmationToken(null);
        userRepository.save(user);

        return "redirect:/login";
    }
}
