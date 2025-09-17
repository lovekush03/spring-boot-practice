//package com.example.demo.Controller;
//
//import com.example.demo.Repository.DynamoDBRepository;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/dynamodb")
//public class DynamoDBController {
//
//    private final DynamoDBRepository repository;
//
//    public DynamoDBController(DynamoDBRepository repository) {
//        this.repository = repository;
//    }
//
//
//    @PostMapping("/create/{tableName}")
//    public String createTable(@PathVariable String tableName) {
//        repository.createTable(tableName);
//        return "Table " + tableName + " created successfully!";
//    }
//
//
//}
