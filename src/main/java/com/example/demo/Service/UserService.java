package com.example.demo.Service;

import com.example.demo.DTO.UserRequestDTO;
import com.example.demo.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;
import software.amazon.awssdk.services.dynamodb.model.PutItemRequest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    private static Logger logger = LoggerFactory.getLogger(UserService.class);

    private DynamoDbClient dynamoDbClient;

    private DynamoDbTable<User> userTable;

    public UserService(DynamoDbClient dynamoDbClient) {
        logger.info("User Service Constructor Called");
        try {
            this.dynamoDbClient = dynamoDbClient;

            DynamoDbEnhancedClient enhancedClient = DynamoDbEnhancedClient.builder().dynamoDbClient(dynamoDbClient).build();
            this.userTable = enhancedClient.table("MyTable", TableSchema.fromBean(User.class));
        } catch (Exception e) {
            logger.info("[UserService] Exception Occured : ", e);
        }
    }

    @Retryable(
            value = {RuntimeException.class},
            maxAttempts = 3,
            backoff = @Backoff(delay = 1000, multiplier = 2)   //exponential backoff 1s->2s->4s
    )
    public ResponseEntity<?> testRetry() {
        logger.info("[User Controller -> Retryable Code] : Calling External Service");
        throw new RuntimeException("Service Temporarily Unavailable");
    }

    @Recover
    public ResponseEntity<?> recoverMethod(RuntimeException e){
        logger.info("[User Service Recover Method] All Retries Failed");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Api not Responding");
    }

    public void addUser(UserRequestDTO userRequestDTO) {

        User user = new User();
        user.setId(userRequestDTO.getId());
        user.setName(userRequestDTO.getName());
        user.setAge(userRequestDTO.getAge());
        /*
        Map<String, AttributeValue> item = new HashMap<>();
        item.put("Id", AttributeValue.builder().s(id).build());
        item.put("Name", AttributeValue.builder().s(name).build());

        dynamoDbClient.putItem(PutItemRequest.builder()
                .tableName("MyTable") // Must match your CLI table name
                .item(user)
                .build());
        */
        userTable.putItem(user);

        logger.info(" User inserted -> Id: {}, Name: {}, Age: {}", user.getId(), user.getName(), user.getAge());
    }

//    public List<User> showAllUsers(){
//        userTable.
//    }
}
