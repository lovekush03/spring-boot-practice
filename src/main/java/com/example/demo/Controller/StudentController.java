//package com.example.demo.Controller;
//
//import com.example.demo.Service.StudentService;
//import com.example.demo.Models.Student;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/students")
//public class StudentController {
//
//    private final StudentService service;
//
//    public StudentController(StudentService service) {
//        this.service = service;
//    }
//
//    @PostMapping
//    public String createStudent(@RequestBody Student student) {
//        service.saveStudent(student);
//        return "Student saved!";
//    }
//
//    @GetMapping("/{id}")
//    public Student getStudent(@PathVariable String id) {
//        return service.getStudent(id);
//    }
//}
