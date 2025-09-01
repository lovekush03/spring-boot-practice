package com.example.demo.Service;

import com.example.demo.entity.User2;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    @Async
    public void sendNotification(User2 newUser){
        logger.info("Sending Notification to User: {} on Thread: {}",newUser.getId(),Thread.currentThread().getName());
        try {
            Thread.sleep(3000); // Sending Notification
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        logger.info("Notification Sent to User: {} successfully",newUser.getId());
    }
}
