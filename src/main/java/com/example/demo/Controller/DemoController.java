package com.example.demo.Controller;

import com.example.demo.DTO.UserDTO;
import com.example.demo.Exception.InvalidUserException;
import com.example.demo.Service.ScopedService;
import com.example.demo.Models.GreetRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class DemoController {

    private static final Logger logger = LoggerFactory.getLogger(DemoController.class);

    @Autowired
    private ScopedService scopedServiceInstance1;

    @Autowired
    private ScopedService scopedServiceInstance2;

    @Value("${spring.application.name}")    //Acessing variables from appication.properties file
    private String appname;

    @Value("${app.message}")
    private String message;

    @GetMapping("/hello")
    public String sayHello(@RequestParam String name) {
        return "Hello " + name + " Welcome to : " + appname;
    }

    @GetMapping("/message")
    public String getMessage() {
        return "Message: " + message;
    }

    @GetMapping("/greeting")
    public String greet(@RequestParam String name) {
        return "Good Morning " + name;
    }

    @PostMapping("/greet")
    public ResponseEntity<?> greet(@RequestBody GreetRequest req) {
        return ResponseEntity.ok("Hi " + req.getName());
    }

    @PostMapping("/users")
    public ResponseEntity<?> createUser(@Valid @RequestBody UserDTO user, BindingResult result) throws InvalidUserException {
        if (result.hasErrors()) {
            throw new InvalidUserException();
        }
        return ResponseEntity.ok("User Created");
    }

    @GetMapping("/test-scope")
    public String testScope() {
        logger.info("testScope() method called from DemoController");
        return "Scoped Service Instance 1: " + scopedServiceInstance1.getScopeInfo() + "\nScoped Service Instance 2: " + scopedServiceInstance2.getScopeInfo();
    }

    @PostMapping("/users/register")
    public ResponseEntity<?> createNewUser(@Valid @RequestBody UserDTO user, BindingResult result) {
        return null;
    }
}