package com.example.demo;

import com.example.demo.item.Item;
import com.example.demo.item.ItemRepository;
import com.example.demo.item.ItemServiceImplementation;
import com.example.demo.user.Role;
import com.example.demo.user.User;
import com.example.demo.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ItemServiceImplementationTest {

    private ItemServiceImplementation service;
    private ItemRepository itemRepository;
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        itemRepository = mock(ItemRepository.class);
        userRepository = mock(UserRepository.class);
        service = new ItemServiceImplementation(itemRepository, userRepository);
    }

    private User adminUser() {
        return User.builder()
                .id(1L)
                .role(Role.ADMIN)
                .build();
    }

    @Test
    void testCreateItem_Success() {
        Item item = new Item();

        when(userRepository.findByIdAndRole(1L, Role.ADMIN))
                .thenReturn(Optional.of(adminUser()));
        when(itemRepository.save(item)).thenReturn(item);

        Item result = service.createItem(1L, item);

        assertEquals(item, result);
    }

    @Test
    void testCreateItem_NotAdmin_ShouldThrow() {
        when(userRepository.findByIdAndRole(1L, Role.ADMIN))
                .thenReturn(Optional.empty());

        assertThrows(IllegalStateException.class, () ->
                service.createItem(1L, new Item())
        );
    }

    @Test
    void testUpdateItem_Success() {
        Item existing = new Item();
        existing.setId(10L);

        Item updatedReq = new Item();
        updatedReq.setName("New");

        when(userRepository.findByIdAndRole(1L, Role.ADMIN))
                .thenReturn(Optional.of(adminUser()));

        when(itemRepository.findById(10L))
                .thenReturn(Optional.of(existing));

        when(itemRepository.save(existing))
                .thenReturn(existing);

        Item updated = service.updateItem(1L, 10L, updatedReq);

        assertEquals("New", updated.getName());
    }

    @Test
    void testUpdateItem_NotFound() {
        when(userRepository.findByIdAndRole(1L, Role.ADMIN))
                .thenReturn(Optional.of(adminUser()));

        when(itemRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () ->
                service.updateItem(1L, 99L, new Item())
        );
    }

    @Test
    void testDeleteItem_Success() {
        when(userRepository.findByIdAndRole(1L, Role.ADMIN))
                .thenReturn(Optional.of(adminUser()));

        when(itemRepository.existsById(5L))
                .thenReturn(true);

        doNothing().when(itemRepository).deleteById(5L);

        assertDoesNotThrow(() -> service.deleteItem(1L, 5L));
    }

    @Test
    void testDeleteItem_NotFound() {
        when(userRepository.findByIdAndRole(1L, Role.ADMIN))
                .thenReturn(Optional.of(adminUser()));

        when(itemRepository.existsById(88L))
                .thenReturn(false);

        assertThrows(IllegalArgumentException.class, () ->
                service.deleteItem(1L, 88L)
        );
    }

    @Test
    void testGetAllItems() {
        Item item = new Item();
        item.setId(1L);

        Page<Item> page = new PageImpl<>(List.of(item));

        when(itemRepository.findAll(
                (Specification<Item>) any(),
                any(Pageable.class)
        )).thenReturn(page);

        Page<Item> result = service.getAllItems(
                null, null, null, null, Pageable.unpaged()
        );

        assertEquals(1, result.getContent().size());
        assertEquals(1L, result.getContent().get(0).getId());
    }

    @Test
    void testGetItemById() {
        Item item = new Item();
        item.setId(44L);

        when(itemRepository.findById(44L))
                .thenReturn(Optional.of(item));

        Optional<Item> result = service.getItemById(44L);

        assertTrue(result.isPresent());
        assertEquals(44L, result.get().getId());
    }
}

