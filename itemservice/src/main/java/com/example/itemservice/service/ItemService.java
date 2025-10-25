package com.example.itemservice.service;

import com.example.itemservice.model.Item;
import com.example.itemservice.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    private final ItemRepository repository;

    public ItemService(ItemRepository repository) {
        this.repository = repository;
    }

    public Item createItem(Item item) {
        repository.save(item);
        return item;
    }

    public Optional<Item> getItemById(String id) {
        return repository.findById(id);
    }

    public List<Item> getAllItems() {
        return repository.findAll();
    }

    public void deleteItem(String id) {
        repository.delete(id);
    }
}
