//package com.example.demo.entity;
//
//import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbAttribute;
//import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
//import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;
//
//@DynamoDbBean
//public class User {
//
//    private String id;
//    private String name;
//    private int age;
//
//    public User(){
//        //no - arg constructor
//    }
//
//    public User(String id, String name, int age){
//        this.id = id;
//        this.name = name;
//        this.age = age;
//    }
//
//    @DynamoDbPartitionKey
//    @DynamoDbAttribute("Id")
//    public String getId() {
//        return id;
//    }
//
//    public void setId(String id) {
//        this.id = id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public int getAge() {
//        return age;
//    }
//
//    public void setAge(int age) {
//        this.age = age;
//    }
//}
