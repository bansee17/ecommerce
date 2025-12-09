package com.example.demo.order;

import com.example.demo.item.Item;
import com.example.demo.item.ItemRepository;
import com.example.demo.order.pojo.CreateOrderRequest;
import com.example.demo.orderitem.OrderItem;
import com.example.demo.user.Role;
import com.example.demo.user.User;
import com.example.demo.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImplementation implements OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ItemRepository itemRepository;


    private User getUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new IllegalStateException("User not found"));
    }

    private Order getOrderOrThrow(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalStateException("Order not found"));
    }

    private void validateOwnershipOrAdmin(User user, Order order) {
        if (user.getRole() != Role.ADMIN &&
                !order.getUser().getId().equals(user.getId())) {
            throw new IllegalStateException("Access denied: Not your order");
        }
    }

    @Override
    public List<Order> getAllOrders(Long userId) {
        User user = getUser(userId);

        if (user.getRole() == Role.ADMIN) {
            return orderRepository.findAll()
                    .stream()
                    .filter(order -> !Boolean.TRUE.equals(order.getIsDeleted()))
                    .toList();
        }

        return orderRepository.findByUserId(userId)
                .stream()
                .filter(order -> !Boolean.TRUE.equals(order.getIsDeleted()))
                .toList();
    }

    @Override
    public Order getOrderById(Long userId, Long orderId) {
        User user = getUser(userId);
        Order order = getOrderOrThrow(orderId);

        validateOwnershipOrAdmin(user, order);

        if (Boolean.TRUE.equals(order.getIsDeleted())) {
            throw new IllegalStateException("Order was deleted");
        }

        return order;
    }

    @Override
    public Order createOrder(Long userId, CreateOrderRequest request) {
        User user = getUser(userId);

        Order order = new Order();
        order.setCreatedAt(Instant.now());
        order.setStatus(OrderStatus.valueOf(OrderStatus.PENDING.name()));
        order.setUser(user);

        List<OrderItem> orderItems = request.getItems().stream().map(reqItem -> {

            Item item = itemRepository.findById(reqItem.getItemId())
                    .orElseThrow(() -> new IllegalStateException("Item not found: " + reqItem.getItemId()));

            if (item.getStock() < reqItem.getQuantity()) {
                throw new IllegalStateException("Insufficient stock for item: " + item.getName());
            }

            item.setStock(item.getStock() - reqItem.getQuantity());
            itemRepository.save(item);

            return OrderItem.builder()
                    .order(order)
                    .item(item)
                    .quantity(reqItem.getQuantity())
                    .price(item.getPrice())
                    .build();

        }).toList();

        order.setItems(orderItems);

        return orderRepository.save(order);
    }

    @Override
    public Order updateOrder(Long userId, Long orderId, OrderStatus status) {

        if (status != OrderStatus.CANCELLED) {
            throw new IllegalStateException("Only cancellation is allowed via update");
        }

        User user = getUser(userId);
        Order order = getOrderOrThrow(orderId);
        validateOwnershipOrAdmin(user, order);

        if (Boolean.TRUE.equals(order.getIsDeleted())) {
            throw new IllegalStateException("Cannot update deleted order");
        }

        order.setStatus(OrderStatus.valueOf(OrderStatus.CANCELLED.name()));

        return orderRepository.save(order);

    }

    @Override
    public void deleteOrder(Long userId, Long orderId) {
        User user = getUser(userId);
        Order order = getOrderOrThrow(orderId);

        validateOwnershipOrAdmin(user, order);

        throw new IllegalStateException("Only cancelled orders can be deleted");
    }
}