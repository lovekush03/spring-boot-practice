package com.example.demo.Repository;

import com.example.demo.entity.User2;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User2, String> {

}
