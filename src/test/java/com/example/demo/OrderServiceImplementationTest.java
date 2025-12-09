package com.example.demo;

import com.example.demo.item.Item;
import com.example.demo.item.ItemRepository;
import com.example.demo.order.Order;
import com.example.demo.order.OrderRepository;
import com.example.demo.order.OrderServiceImplementation;
import com.example.demo.order.OrderStatus;
import com.example.demo.order.pojo.CreateOrderItem;
import com.example.demo.order.pojo.CreateOrderRequest;
import com.example.demo.user.Role;
import com.example.demo.user.User;
import com.example.demo.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceImplementationTest {

    private OrderRepository orderRepository;
    private UserRepository userRepository;
    private ItemRepository itemRepository;
    private OrderServiceImplementation orderService;

    private User user;
    private Order order;
    private Item item;

    @BeforeEach
    void setUp() {
        orderRepository = mock(OrderRepository.class);
        userRepository = mock(UserRepository.class);
        itemRepository = mock(ItemRepository.class);

        orderService = new OrderServiceImplementation(orderRepository, userRepository, itemRepository);

        user = new User();
        user.setId(1L);
        user.setRole(Role.USER);

        order = new Order();
        order.setId(1L);
        order.setUser(user);
        order.setIsDeleted(false);
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(Instant.now());

        item = new Item();
        item.setId(1L);
        item.setName("Item1");
        item.setStock(10);
        item.setPrice(100.0);
    }

    @Test
    void testGetAllOrders_AsUser() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(orderRepository.findByUserId(1L)).thenReturn(Optional.of(order));

        List<Order> orders = orderService.getAllOrders(1L);

        assertEquals(1, orders.size());
        assertEquals(order.getId(), orders.get(0).getId());
    }

    @Test
    void testGetAllOrders_AsAdmin() {
        user.setRole(Role.ADMIN);
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(orderRepository.findAll()).thenReturn(List.of(order));

        List<Order> orders = orderService.getAllOrders(1L);

        assertEquals(1, orders.size());
        assertEquals(order.getId(), orders.get(0).getId());
    }

    @Test
    void testGetOrderById_Success() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        Order result = orderService.getOrderById(1L, 1L);

        assertEquals(order.getId(), result.getId());
    }

    @Test
    void testGetOrderById_NotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(orderRepository.findById(1L)).thenReturn(Optional.empty());

        Exception ex = assertThrows(IllegalStateException.class, () ->
                orderService.getOrderById(1L, 1L));

        assertEquals("Order not found", ex.getMessage());
    }

    @Test
    void testCreateOrder_Success() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        when(itemRepository.findById(1L)).thenReturn(Optional.of(item));

        when(orderRepository.save(any(Order.class))).thenAnswer(i -> i.getArgument(0));
        when(itemRepository.save(any(Item.class))).thenAnswer(i -> i.getArgument(0));

        CreateOrderItem requestItem = new CreateOrderItem(1L, 2); // itemId=1, quantity=2
        CreateOrderRequest request = new CreateOrderRequest(List.of(requestItem));

        Order created = orderService.createOrder(1L, request);

        assertEquals(user.getId(), created.getUser().getId());
        assertEquals(1, created.getItems().size());
        assertEquals(8, item.getStock()); // stock reduced

        verify(itemRepository, times(1)).save(item);
        verify(orderRepository, times(1)).save(created);
    }

    @Test
    void testCreateOrder_InsufficientStock() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        item.setStock(1);
        when(itemRepository.findById(1L)).thenReturn(Optional.of(item));

        var requestItem = new CreateOrderItem(1L, 2);
        var request = new CreateOrderRequest(List.of(requestItem));

        Exception ex = assertThrows(IllegalStateException.class, () ->
                orderService.createOrder(1L, request));

        assertTrue(ex.getMessage().contains("Insufficient stock"));
    }


    @Test
    void testUpdateOrder_SuccessCancel() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenAnswer(i -> i.getArgument(0));

        Order updated = orderService.updateOrder(1L, 1L, OrderStatus.CANCELLED);

        assertEquals(OrderStatus.CANCELLED, updated.getStatus());
    }

    @Test
    void testUpdateOrder_InvalidStatus() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        Exception ex = assertThrows(IllegalStateException.class, () ->
                orderService.updateOrder(1L, 1L, OrderStatus.CONFIRMED));

        assertEquals("Only cancellation is allowed via update", ex.getMessage());
    }

    @Test
    void testDeleteOrder_AccessDenied() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        Exception ex = assertThrows(IllegalStateException.class, () ->
                orderService.deleteOrder(1L, 1L));

        assertEquals("Only cancelled orders can be deleted", ex.getMessage());
    }
}

