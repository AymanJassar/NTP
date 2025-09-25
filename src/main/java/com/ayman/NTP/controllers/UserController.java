package com.ayman.NTP.controllers;

import com.ayman.NTP.exception.DuplicateUserException;
import com.ayman.NTP.exception.UserNotFoundException;
import com.ayman.NTP.model.entities.dtos.RegisterUserRequest;
import com.ayman.NTP.model.entities.dtos.UserDto;
import com.ayman.NTP.services.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.UUID;
@AllArgsConstructor
@RestController
@RequestMapping("users")
public class UserController
{
    private final UserService userService;
    @GetMapping
    Iterable<UserDto> findAllUsers()
    {
        return userService.findAllUsers();
    }
    @GetMapping("/{id}")
    public UserDto getUser(@PathVariable UUID id)
    {
        return userService.getUser(id);
    }
    @PostMapping
    public ResponseEntity<?> registerUser(@Valid @RequestBody RegisterUserRequest request)
    {
        var userDto=userService.registerUser(request);
        return ResponseEntity.ok().body(userDto);
    }
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable UUID id)
    {
        userService.deleteUser(id);
    }

    @ExceptionHandler(DuplicateUserException.class)
    public ResponseEntity<Map<String, String>> handleDuplicateUser()
    {
        return ResponseEntity.badRequest().body(Map.of("User", "Email is already registered."));
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Void> handleUserNotFound()
    {
        return ResponseEntity.notFound().build();
    }
}
