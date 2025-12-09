package com.example.demo.item.factory;

import com.example.demo.category.factory.CategoryFactory;
import com.example.demo.item.Item;
import com.example.demo.rest.model.RestItem;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.Collections;
import java.util.Optional;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class RestItemFactory {

    public static RestItem buildRestItem(Item item) {

        return Optional.ofNullable(item)
                .map(src -> {
                    RestItem restItem = new RestItem();
                    restItem.setId(Math.toIntExact(src.getId()));
                    restItem.setName(src.getName());
                    restItem.setDescription(src.getDescription());
                    restItem.setPrice(src.getPrice());
                    restItem.setStock(src.getStock());
                    restItem.setCategories(
                            Optional.ofNullable(src.getCategories())
                                    .orElse(Collections.emptyList())
                                    .stream()
                                    .map(CategoryFactory::buildRestCategory)
                                    .toList()
                    );
                    return restItem;
                })
                .orElse(null);
    }
}
