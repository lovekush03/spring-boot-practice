package com.example.demo.Service;

import com.example.demo.CustomAnnotation.LogExecutionTime;
import com.example.demo.entity.User2;
import com.example.demo.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class User2Service {

    private final UserRepository userRepository;

    public User2Service(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @LogExecutionTime
    public void create(User2 newUser){
        userRepository.save(newUser);
    }

    @LogExecutionTime
    public List<User2> findAllUsers() {
        return userRepository.findAll();
    }
}
