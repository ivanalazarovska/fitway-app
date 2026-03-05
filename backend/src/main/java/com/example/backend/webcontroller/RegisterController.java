package com.example.backend.webcontroller;

import com.example.backend.models.exceptions.InvalidArgumentsException;
import com.example.backend.models.exceptions.InvalidUserCredentialsException;
import com.example.backend.models.exceptions.PasswordsDoNotMatchException;
import com.example.backend.models.exceptions.UsernameAlreadyExistsException;
import com.example.backend.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/register")
@Validated
@CrossOrigin(origins="http://localhost:3000", allowCredentials = "true")
public class RegisterController {

    private final AuthService authService;

    public RegisterController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("")
    public ResponseEntity<String> register(@RequestParam String username,
                                           @RequestParam String password,
                                           @RequestParam String repeatPassword,
                                           @RequestParam String name,
                                           @RequestParam String surname,
                                           @RequestParam String email,
                                           @RequestParam String goal) {
        try {
            this.authService.register(username, password, repeatPassword, name, surname, email, goal);
            return ResponseEntity.ok("Registration successful");
        } catch (PasswordsDoNotMatchException | InvalidUserCredentialsException | UsernameAlreadyExistsException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

}
