package com.example.demo.controller;

import com.example.demo.models.CalculatorRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/calculator")
@Tag(name = "Calculator API", description = "Api for creating Calculator Functionality")
public class CalculatorContoller {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/add")
    @Operation(summary = "Add Numbers", description = "Adds two numbers passed using Request Parameters")
    public String addition(@RequestParam int num1, @RequestParam int num2) {
        int result = num1 + num2;
        return "Result: " + result;
    }

    @PostMapping("/add")
    @Operation(summary = "Add numbers", description = "Add two numbers passed as JSON in request body")
    public String addition(@RequestBody CalculatorRequest req) {
        int result = req.getNum1() + req.getNum2();
        return "Result: " + result;
    }

    @GetMapping("/multiply")
    @Operation(summary = "Multiply Numbers", description = "Multiply Two Numbers passed using Request Parameters")
    public String multiply(@RequestParam int num1, @RequestParam int num2) {
        int result = num1 * num2;
        return "Result: " + result;
    }

    @PostMapping("/multiply")
    @Operation(summary = "Multiply Numbers", description = "Multiply Two Numbers passed using Request Parameters")
    public String multiply(@RequestBody CalculatorRequest req) {
        int result = req.getNum1() * req.getNum2();
        return "Multiplication Result: " + result;
    }

    @GetMapping("/divide")
    public ResponseEntity<?> divide(@RequestParam int num1, @RequestParam int num2) {
        try{
            String url = "http://localhost:9090/calculator/divide?num1=" + num1 + "&num2=" + num2;
            return restTemplate.getForEntity(url, String.class);
        }catch (HttpClientErrorException exp){
            return ResponseEntity.status(exp.getStatusCode()).body(exp.getResponseBodyAsString());
        }
    }
}
