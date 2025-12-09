package com.example.demo.category.factory;

import com.example.demo.category.Category;
import com.example.demo.rest.model.RestCategory;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class CategoryFactory {

    public static Category buildCategory(RestCategory restCategory) {

        return Optional.ofNullable(restCategory)
                .map(category -> Category.builder()
                        .id(category.getId())
                        .name(category.getName())
                        .parent(
                                Optional.ofNullable(category.getParent())
                                        .map(parent -> Category.builder()
                                                .id(parent.getId())
                                                .build())
                                        .orElse(null)
                        )
                        .build())
                .orElse(null);
    }

    public static List<Category> buildCategories(List<RestCategory> restCategories) {

        return Optional.ofNullable(restCategories)
                .orElse(Collections.emptyList())
                .stream()
                .map(CategoryFactory::buildCategory)
                .toList();
    }

    public static RestCategory buildRestCategory(Category category) {

        return Optional.ofNullable(category)
                .map(src -> {
                    RestCategory restCategory = new RestCategory();
                    restCategory.setId(src.getId());
                    restCategory.setName(src.getName());

                    restCategory.setParent(
                            Optional.ofNullable(src.getParent())
                                    .map(parent -> {
                                        RestCategory rest = new RestCategory();
                                        rest.setId(parent.getId());
                                        rest.setName(parent.getName());
                                        return rest;
                                    })
                                    .orElse(null)
                    );

                    return restCategory;
                })
                .orElse(null);
    }

}
