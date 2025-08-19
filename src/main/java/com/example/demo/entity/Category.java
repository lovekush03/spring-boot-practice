package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Category {
    @JsonProperty("category_id")
    private String id;
    @JsonProperty("category_name")
    private String name;

    public Category() {
    }

    public Category(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public String getId(){
        return id;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setId(String id){
        this.id = id;
    }
}
