//package com.example.demo.Repository;
//
//import org.springframework.stereotype.Repository;
//import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
//import software.amazon.awssdk.services.dynamodb.model.*;
//
//@Repository
//public class DynamoDBRepository {
//
//    private final DynamoDbClient dynamoDbClient;
//
//    public DynamoDBRepository(DynamoDbClient dynamoDbClient) {
//        this.dynamoDbClient = dynamoDbClient;
//    }
//
//    public void createTable(String tableName) {
//        CreateTableRequest request = CreateTableRequest.builder()
//                .tableName(tableName)
//                .keySchema(KeySchemaElement.builder()
//                        .attributeName("id")
//                        .keyType(KeyType.HASH)
//                        .build())
//                .attributeDefinitions(AttributeDefinition.builder()
//                        .attributeName("id")
//                        .attributeType(ScalarAttributeType.S)
//                        .build())
//                .provisionedThroughput(ProvisionedThroughput.builder()
//                        .readCapacityUnits(5L)
//                        .writeCapacityUnits(5L)
//                        .build())
//                .build();
//
//        dynamoDbClient.createTable(request);
//    }
//}
