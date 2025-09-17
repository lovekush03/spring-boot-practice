//package com.example.demo.Service;
//
//
//import com.example.demo.Models.Student;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.stereotype.Service;
//import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
//import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
//import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
//import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
//
//@Service
//public class StudentService {
//
//    private final Logger logger = LoggerFactory.getLogger(StudentService.class);
//
//    private final DynamoDbTable<Student> table;
//
//    public StudentService(DynamoDbClient dynamoDbClient) {
//        DynamoDbEnhancedClient enhancedClient = DynamoDbEnhancedClient.builder()
//                .dynamoDbClient(dynamoDbClient)
//                .build();
//        this.table = enhancedClient.table("Student", TableSchema.fromBean(Student.class));
//    }
//
//    public void saveStudent(Student student) {
//        try {
//            table.putItem(student);
//        } catch (RuntimeException e) {
//            logger.info("[StudentService saveStudent(Student student)] : {0}", e);
//        }
//    }
//
//    public Student getStudent(String id) {
//        return table.getItem(r -> r.key(k -> k.partitionValue(id)));
//    }
//}