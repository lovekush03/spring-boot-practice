package com.example.demo.models;

public class GreetRequest {
    String name;
    public GreetRequest(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
}
