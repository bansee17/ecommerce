package com.example.demo;

import com.example.demo.order.Order;
import com.example.demo.order.OrderController;
import com.example.demo.order.OrderService;
import com.example.demo.rest.model.RestCreateOrderRequest;
import com.example.demo.rest.model.RestOrder;
import com.example.demo.rest.model.RestUpdateOrderRequest;
import com.example.demo.rest.model.RestUpdateOrderStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class OrderControllerTest {

    private OrderService orderService;
    private OrderController controller;

    @BeforeEach
    void setUp() {
        orderService = mock(OrderService.class);
        controller = new OrderController(orderService);
    }

    @Test
    void testGetOrderById() {
        Order order = new Order();
        order.setId(10L);

        when(orderService.getOrderById(1L, 10L)).thenReturn(order);

        ResponseEntity<?> response = controller.getOrderById(10);

        assertEquals(200, response.getStatusCode().value());
        assertEquals(Long.valueOf(10L), ((RestOrder) response.getBody()).getId());
    }

    @Test
    void testGetAllOrders() {
        Order order = new Order();
        order.setId(3L);

        when(orderService.getAllOrders(1L)).thenReturn(List.of(order));

        ResponseEntity<List<RestOrder>> response = controller.getAllOrders();

        assertEquals(1, response.getBody().size());
        assertEquals(Long.valueOf(3L), response.getBody().get(0).getId());
    }

    @Test
    void testCreateOrder() {
        RestCreateOrderRequest request = new RestCreateOrderRequest();

        Order order = new Order();
        order.setId(5L);

        when(orderService.createOrder(eq(1L), any()))
                .thenReturn(order);

        ResponseEntity<RestOrder> response = controller.createOrder(request);

        assertEquals(201, response.getStatusCode().value());
        assertEquals(Long.valueOf(5L), response.getBody().getId());
    }

    @Test
    void testUpdateOrder() {
        RestUpdateOrderRequest request = new RestUpdateOrderRequest();
        request.setStatus(RestUpdateOrderStatus.CANCELLED); // use correct enum

        Order updated = new Order();
        updated.setId(7L);

        when(orderService.updateOrder(eq(1L), eq(7L), any()))
                .thenReturn(updated);

        ResponseEntity<RestOrder> response = controller.updateOrder(7, request);

        assertEquals(200, response.getStatusCode().value());
        assertEquals(Long.valueOf(7L), response.getBody().getId());
    }

    @Test
    void testDeleteOrder() {
        doNothing().when(orderService).deleteOrder(1L, 9L);

        ResponseEntity<Void> response = controller.deleteOrder(9);

        assertEquals(204, response.getStatusCode().value());
    }
}
