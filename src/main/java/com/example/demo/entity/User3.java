package com.example.demo.entity;

import com.example.demo.Enum.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "User")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User3 {
    @Id
    private ObjectId id;
    private String userName;
    private String password;
    @DBRef
    private List<ObjectId> productIdList;
    private List<Role> roles;
}
