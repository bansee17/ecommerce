package com.example.demo.item;

import com.example.demo.item.factory.ItemFactory;
import com.example.demo.item.factory.RestItemFactory;
import com.example.demo.rest.api.ItemsApi;
import com.example.demo.rest.model.RestCreateItemRequest;
import com.example.demo.rest.model.RestItem;
import com.example.demo.rest.model.RestUpdateItemRequest;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

import static com.example.demo.item.factory.RestItemFactory.buildRestItem;

@RestController
@AllArgsConstructor
public class ItemController implements ItemsApi {

    private final ItemService itemService;

    @Override
    public ResponseEntity<RestItem> createItem(RestCreateItemRequest restCreateItemRequest) {
        Item item = itemService.createItem(1L, ItemFactory.buildItem(restCreateItemRequest));
        return ResponseEntity.ok(buildRestItem(item));
    }

    @Override
    public ResponseEntity<List<RestItem>> getAllItems(Optional<String> name, Optional<String> category, Optional<Double> minPrice, Optional<Double> maxPrice) {
        Page<Item> page = itemService.getAllItems(
                name.orElse(null),
                category.orElse(null),
                minPrice.orElse(null),
                maxPrice.orElse(null),
                Pageable.unpaged()
        );

        List<RestItem> response = page.getContent().stream()
                .map(RestItemFactory::buildRestItem)
                .toList();

        return ResponseEntity.ok(response);
    }


    @Override
    public ResponseEntity<RestItem> getItemById(Integer itemId) {
        Item item = itemService.getItemById(Long.valueOf(itemId))
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));
        return ResponseEntity.ok(buildRestItem(item));
    }

    @Override
    public ResponseEntity<Void> deleteItem(Integer itemId) {
        itemService.deleteItem(1L, Long.valueOf(itemId));
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<RestItem> updateItem(Integer itemId, RestUpdateItemRequest restUpdateItemRequest) {
        Item updatedItem = itemService.updateItem(1L,
                itemId.longValue(),
                ItemFactory.buildItemUpdate(restUpdateItemRequest)
        );

        return ResponseEntity.ok(buildRestItem(updatedItem));
    }
}