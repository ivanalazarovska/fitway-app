package com.example.backend.webcontroller;

import com.example.backend.service.AuthService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/logout")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class LogoutController {

    private final AuthService authService;

    public LogoutController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("")
    public ResponseEntity<String> logout(@RequestParam String username,
                                         HttpServletResponse response) {

        // 🔹 Го ажурира статусот во базата (LOGGED_OUT)
        authService.logout(username);

        // 🔹 Го брише cookie-то
        Cookie cookie = new Cookie("username", null);
        cookie.setPath("/");
        cookie.setMaxAge(0);
        response.addCookie(cookie);

        return ResponseEntity.ok("User logged out successfully");
    }
}
