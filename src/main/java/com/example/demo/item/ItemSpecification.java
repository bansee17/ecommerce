package com.example.demo.item;

import com.example.demo.category.Category;
import com.example.demo.category.Category_;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

public class ItemSpecification {

    public static Specification<Item> filter(String name, String category, Double minPrice, Double maxPrice) {
        return (root, query, cb) -> {
            Predicate predicate = cb.conjunction();

            if (name != null) {
                predicate = cb.and(predicate,
                        cb.like(cb.lower(root.get(Item_.name)), "%" + name.toLowerCase() + "%"));
            }

            if (category != null) {
                Join<Item, Category> join = root.join(Item_.categories);
                predicate = cb.and(predicate,
                        cb.equal(cb.lower(join.get(Category_.name)), category.toLowerCase()));
            }

            if (minPrice != null) {
                predicate = cb.and(predicate, cb.ge(root.get(Item_.price), minPrice));
            }

            if (maxPrice != null) {
                predicate = cb.and(predicate, cb.le(root.get(Item_.price), maxPrice));
            }

            return predicate;
        };
    }
}