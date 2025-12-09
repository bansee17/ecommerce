package com.example.demo.item;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ItemService {

    Page<Item> getAllItems(String name, String category, Double minPrice, Double maxPrice, Pageable pageable);

    Optional<Item> getItemById(Long id);

    Item createItem(Long userId, Item item);

    Item updateItem(Long userId, Long id, Item item);

    void deleteItem(Long userId, Long id);

}