package com.example.demo.controller;

import com.example.demo.DTO.UserRequestDTO;
import com.example.demo.Service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@Tag(name="User API", description = "API fo managing Users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping
    @Operation(summary = "Add User", description = "Stores a new user in DynamoDB")
    public String createUser(@RequestBody UserRequestDTO user) {
        userService.addUser(user);
        return "User created with id: " + user.getId();
    }

    @GetMapping("/retry-reset")
    public ResponseEntity<?> testRetry(){
        return userService.testRetry();
    }

}
