package com.example.demo.order;

import com.example.demo.order.factory.RestOrderFactory;
import com.example.demo.rest.api.OrdersApi;
import com.example.demo.rest.model.RestCreateOrderRequest;
import com.example.demo.rest.model.RestOrder;
import com.example.demo.rest.model.RestUpdateOrderRequest;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.example.demo.order.factory.OrderFactory.buildItemUpdate;
import static com.example.demo.order.factory.OrderFactory.buildOrder;
import static com.example.demo.order.factory.RestOrderFactory.buildRestOrder;

@RestController
@AllArgsConstructor
public class OrderController implements OrdersApi {

    private final OrderService orderService;


    @Override
    public ResponseEntity<RestOrder> getOrderById(Integer orderId) {
        Order order = orderService.getOrderById(1L, orderId.longValue());
        return ResponseEntity.ok(buildRestOrder(order));
    }

    @Override
    public ResponseEntity<List<RestOrder>> getAllOrders() {
        List<RestOrder> restOrders = orderService.getAllOrders(1L)
                .stream()
                .map(RestOrderFactory::buildRestOrder)
                .toList();
        return ResponseEntity.ok(restOrders);
    }

    @Override
    public ResponseEntity<RestOrder> createOrder(RestCreateOrderRequest restCreateOrderRequest) {
        Order order = orderService.createOrder(1L, buildOrder(restCreateOrderRequest));
        return ResponseEntity.status(201).body(buildRestOrder(order));
    }

    @Override
    public ResponseEntity<RestOrder> updateOrder(Integer orderId, RestUpdateOrderRequest restUpdateOrderRequest) {
        Order updatedOrder = orderService.updateOrder(1L, orderId.longValue(), buildItemUpdate(restUpdateOrderRequest));
        return ResponseEntity.ok(buildRestOrder(updatedOrder));
    }

    @Override
    public ResponseEntity<Void> deleteOrder(Integer orderId) {
        orderService.deleteOrder(1L, orderId.longValue());
        return ResponseEntity.noContent().build();
    }
}
