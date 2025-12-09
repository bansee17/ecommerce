package com.example.demo.item.factory;

import com.example.demo.category.factory.CategoryFactory;
import com.example.demo.item.Item;
import com.example.demo.rest.model.RestCreateItemRequest;
import com.example.demo.rest.model.RestUpdateItemRequest;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.Optional;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ItemFactory {

    public static Item buildItem(RestCreateItemRequest restItem) {

        return Optional.ofNullable(restItem)
                .map(item -> Item.builder()
                        .name(item.getName())
                        .description(item.getDescription())
                        .price(item.getPrice())
                        .stock(item.getStock())
                        .categories(CategoryFactory.buildCategories(item.getCategories()))
                        .build())
                .orElse(null);
    }

    public static Item buildItemUpdate(RestUpdateItemRequest restItem) {

        return Optional.ofNullable(restItem)
                .map(item -> Item.builder()
                        .name(item.getName())
                        .description(item.getDescription())
                        .price(item.getPrice())
                        .stock(item.getStock())
                        .categories(CategoryFactory.buildCategories(item.getCategories()))
                        .build())
                .orElse(null);
    }
}
