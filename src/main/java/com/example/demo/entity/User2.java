package com.example.demo.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "User")
@Getter
@Setter
public class User2 {
    @Id
    private String id;
    private String name;
    private String email;
    private String phone;
    private String cardNumber;

    public User2() {
    }

    public User2(String name, String email, String phone, String cardNumber){
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.cardNumber = cardNumber;
    }
}
