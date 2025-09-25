package com.ayman.NTP.controllers;

import com.ayman.NTP.model.entities.dtos.LoginRequest;
import com.ayman.NTP.model.entities.dtos.LoginResponse;
import com.ayman.NTP.repositories.UserRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.ayman.NTP.services.AuthService;
import com.ayman.NTP.services.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
@AllArgsConstructor
public class AuthController
{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthService authService;
    private final JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request)
    {
        if (authService.isLocked(request.getPhoneNumber()))
        {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
                    .body(new LoginResponse(false, "Account temporarily locked. Try later.", null, null, null, null));
        }
        if (authService.isRateLimited(request.getPhoneNumber()))
        {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
                    .body(new LoginResponse(false, "Too many attempts. Slow down.", null, null, null, null));
        }

        authService.recordAttempt(request.getPhoneNumber());
        var userOpt = userRepository.findByPhoneNumber(request.getPhoneNumber());
        if (userOpt.isEmpty())
        {
            authService.onFailedAttempt(request.getPhoneNumber());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new LoginResponse(false, "Invalid credentials", null, null, null, null));
        }

        var user = userOpt.get();
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword()))
        {
            authService.onFailedAttempt(request.getPhoneNumber());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new LoginResponse(false, "Invalid credentials", null, null, null, null));
        }

        authService.onSuccessfulLogin(request.getPhoneNumber());
        String token = jwtService.generateToken(user.getId(), user.getName(), user.getPhoneNumber(), user.getRole());
        var response = new LoginResponse(true, "Login successful", user.getId(), user.getName(), user.getPhoneNumber(), token);
        return ResponseEntity.ok(response);
    }

}
