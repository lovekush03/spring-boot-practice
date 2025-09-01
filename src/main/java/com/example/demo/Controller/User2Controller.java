package com.example.demo.Controller;

import com.example.demo.DTO.User2RequestDTO;
import com.example.demo.entity.User2;
import com.example.demo.Service.NotificationService;
import com.example.demo.Service.User2Service;
import com.example.demo.Utils.MaskingUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/User")
public class User2Controller {

    private final NotificationService notificationService;
    private final User2Service userService;

    public User2Controller(NotificationService notificationService, User2Service userService){
        this.notificationService = notificationService;
        this.userService = userService;
    }

    @PostMapping
    public String createUser(@RequestBody User2RequestDTO userRequest) {
        //Map User Request With User Entity
        User2 newUser = new User2(userRequest.getName(),
                userRequest.getEmail(),
                userRequest.getPhone(),
                userRequest.getCardNumber());
        userService.create(newUser);
        notificationService.sendNotification(newUser);
        return "User Saved Successfully";
    }

    @GetMapping
    public List<User2> showAllUsers() {
        //Display List of Masked Users
        return userService.findAllUsers()
                .stream()
                .map(MaskingUtils::maskUserDetails)
                .toList();
    }


}
