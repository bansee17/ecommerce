package com.example.demo;

import com.example.demo.item.Item;
import com.example.demo.item.ItemController;
import com.example.demo.item.ItemService;
import com.example.demo.rest.model.RestCreateItemRequest;
import com.example.demo.rest.model.RestUpdateItemRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class ItemControllerTest {

    private ItemController controller;
    private ItemService itemService;

    @BeforeEach
    void setUp() {
        itemService = mock(ItemService.class);
        controller = new ItemController(itemService);
    }

    @Test
    void testCreateItem() {
        RestCreateItemRequest req = new RestCreateItemRequest();
        req.setName("Item A");

        Item savedItem = new Item();
        savedItem.setId(1L);

        when(itemService.createItem(eq(1L), ArgumentMatchers.any(Item.class)))
                .thenReturn(savedItem);

        var response = controller.createItem(req);

        assertEquals(200, response.getStatusCode().value());
        assertEquals(1L, response.getBody().getId().longValue());
    }

    @Test
    void testGetAllItems() {
        Item item = new Item();
        item.setId(10L);

        Page<Item> page = new PageImpl<>(List.of(item));

        when(itemService.getAllItems(any(), any(), any(), any(), any()))
                .thenReturn(page);

        var response = controller.getAllItems(
                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
        );

        assertEquals(1, response.getBody().size());
        assertEquals(10L, response.getBody().get(0).getId().longValue());
    }

    @Test
    void testGetItemById() {
        Item item = new Item();
        item.setId(5L);

        when(itemService.getItemById(5L))
                .thenReturn(Optional.of(item));

        var response = controller.getItemById(5);

        assertEquals(5L, response.getBody().getId().longValue());
    }

    @Test
    void testGetItemById_NotFound() {
        when(itemService.getItemById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                IllegalArgumentException.class,
                () -> controller.getItemById(999)
        );
    }

    @Test
    void testDeleteItem() {
        doNothing().when(itemService).deleteItem(1L, 4L);

        var response = controller.deleteItem(4);

        assertEquals(204, response.getStatusCode().value());
    }

    @Test
    void testUpdateItem() {
        RestUpdateItemRequest req = new RestUpdateItemRequest();
        req.setName("Updated");

        Item updated = new Item();
        updated.setId(33L);

        when(itemService.updateItem(eq(1L), eq(33L), any(Item.class)))
                .thenReturn(updated);

        var response = controller.updateItem(33, req);

        assertEquals(33L, response.getBody().getId().longValue());
    }
}