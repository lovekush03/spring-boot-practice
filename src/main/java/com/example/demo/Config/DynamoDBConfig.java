//package com.example.demo.Config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
//import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
//import software.amazon.awssdk.regions.Region;
//import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
//
//import java.net.URI;
//
//@Configuration
//public class DynamoDBConfig {
//
////    @Bean
////    public DynamoDbClient dynamoDbClient() {
////        return DynamoDbClient.builder()
////                .region(Region.of("ap-south-1"))
////                .build();
////    }
//
//    @Bean
//    public DynamoDbClient dynamoDbClient() {
//        return DynamoDbClient.builder()
//                .endpointOverride(URI.create("http://localhost:4566"))
//                .region(Region.AP_SOUTH_1)
//                .credentialsProvider(
//                        StaticCredentialsProvider.create(
//                                AwsBasicCredentials.create("dummy", "dummy") // Dummy creds for LocalStack
//                        )
//                )
//                .build();
//    }
//}
