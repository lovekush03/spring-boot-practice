package com.example.demo.Controller;

import com.example.demo.Models.CalculatorRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/calculator")
@Tag(name = "Calculator API", description = "Api for creating Calculator Functionality")
public class CalculatorController {

    private final RestTemplate restTemplate;

    public CalculatorController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/add")
    @Operation(summary = "Add Numbers", description = "Adds two numbers passed using Request Parameters")
    public String addition(@RequestParam int num1, @RequestParam int num2) {
        String url = "http://localhost:9090/calculator/add?num1="+num1+"&num2="+num2;
        return restTemplate.getForObject(url,String.class);
    }

    @PostMapping("/add")
    @Operation(summary = "Add numbers", description = "Add two numbers passed as JSON in request body")
    public String addition(@RequestBody CalculatorRequest req) {
        String url = "http://localhost:9090/calculator/add";
        return restTemplate.postForObject(url,req, String.class);
    }

    @GetMapping("/subtract")
    public String subtract(@RequestParam int num1, @RequestParam int num2){
        String url = "http://localhost:9090/calculator/subtract?num1="+num1+"&num2="+num2;
        return restTemplate.getForObject(url,String.class);
    }

    @PostMapping("/subtract")
    public String subtract(@RequestBody CalculatorRequest req){
        String url = "http://localhost:9090/calculator/subtract";
        return restTemplate.postForObject(url,req,String.class);
    }

    @GetMapping("/multiply")
    @Operation(summary = "Multiply Numbers", description = "Multiply Two Numbers passed using Request Parameters")
    public String multiply(@RequestParam int num1, @RequestParam int num2) {
        String url = "http://localhost:9090/calculator/multiply?num1="+num1+"&num2="+num2;
        return restTemplate.getForObject(url,String.class);
    }

    @PostMapping("/multiply")
    @Operation(summary = "Multiply Numbers", description = "Multiply Two Numbers passed using Request Parameters")
    public String multiply(@RequestBody CalculatorRequest req) {
        String url = "http://localhost:9090/calculator/multiply";
        return restTemplate.postForObject(url,req,String.class);
    }

    @GetMapping("/divide")
    public ResponseEntity<?> divide(@RequestParam int num1, @RequestParam int num2) {
        try {
            String url = "http://localhost:9090/calculator/divide?num1=" + num1 + "&num2=" + num2;
            return restTemplate.getForEntity(url, String.class);
        } catch (HttpClientErrorException exp) {
            return ResponseEntity.status(exp.getStatusCode()).body(exp.getResponseBodyAsString());
        }
    }

    @PostMapping("/divide")
    public ResponseEntity<?> divide(@RequestBody CalculatorRequest req){
        try{
            String url = "http://localhost:9090/calculator/divide";
            return restTemplate.postForEntity(url, req, String.class);
        }catch (HttpClientErrorException exp){
            return ResponseEntity.status(exp.getStatusCode()).body(exp.getResponseBodyAsString());
        }
    }
}
