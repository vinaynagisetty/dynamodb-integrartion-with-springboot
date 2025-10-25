package com.example.itemservice.repository;

import com.example.itemservice.model.Item;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.*;
import software.amazon.awssdk.enhanced.dynamodb.model.*;
import software.amazon.awssdk.services.dynamodb.model.DynamoDbException;

import java.util.*;

@Slf4j
@Repository
public class ItemRepository {

    private final DynamoDbTable<Item> itemTable;

    public ItemRepository(DynamoDbEnhancedClient enhancedClient) {
        this.itemTable = enhancedClient.table("ItemsTable", TableSchema.fromBean(Item.class));
    }

    public void save(Item item) {
        try {
            itemTable.putItem(item);
            log.info("Saved item: {}", item);
        } catch (DynamoDbException e) {
            log.error("Error saving item", e);
            throw new RuntimeException("Error saving item to DynamoDB", e);
        }
    }

    public Optional<Item> findById(String id) {
        try {
            Item item = itemTable.getItem(Key.builder().partitionValue(id).build());
            return Optional.ofNullable(item);
        } catch (DynamoDbException e) {
            log.error("Error finding item with id: {}", id, e);
            throw new RuntimeException("Error retrieving item", e);
        }
    }

    public List<Item> findAll() {
        List<Item> items = new ArrayList<>();
        itemTable.scan().items().forEach(items::add);
        return items;
    }

    public void delete(String id) {
        try {
            itemTable.deleteItem(Key.builder().partitionValue(id).build());
            log.info("Deleted item with id: {}", id);
        } catch (DynamoDbException e) {
            log.error("Error deleting item", e);
            throw new RuntimeException("Error deleting item", e);
        }
    }
}
