package com.example.itemservice.model;

import lombok.*;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.*;

@DynamoDbBean
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Item {

    private String id;
    private String name;
    private String category;
    private Double price;

    @DynamoDbPartitionKey
    public String getId() {
        return id;
    }
}
