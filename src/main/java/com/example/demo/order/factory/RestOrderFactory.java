package com.example.demo.order.factory;

import com.example.demo.item.factory.RestItemFactory;
import com.example.demo.order.Order;
import com.example.demo.orderitem.OrderItem;
import com.example.demo.rest.model.RestOrder;
import com.example.demo.rest.model.RestOrderItem;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Optional;
import java.util.stream.Collectors;

public class RestOrderFactory {

    public static RestOrder buildRestOrder(Order order) {

        return Optional.ofNullable(order)
                .map(src -> {
                    RestOrder restOrder = new RestOrder();
                    restOrder.setId(src.getId().intValue());
                    restOrder.setCreatedAt(
                            OffsetDateTime.ofInstant(src.getCreatedAt(), ZoneOffset.UTC)
                    );
                    restOrder.setStatus(src.getStatus().name());
                    restOrder.setItems(
                            src.getItems().stream()
                                    .map(RestOrderFactory::mapOrderItem)
                                    .collect(Collectors.toList())
                    );
                    return restOrder;
                })
                .orElse(null);
    }

    private static RestOrderItem mapOrderItem(OrderItem item) {

        return Optional.ofNullable(item)
                .map(src -> {
                    RestOrderItem restOrderItem = new RestOrderItem();
                    restOrderItem.setId(src.getId().intValue());
                    restOrderItem.setQuantity(src.getQuantity());
                    restOrderItem.setPrice(src.getPrice());
                    restOrderItem.setItem(RestItemFactory.buildRestItem(src.getItem()));
                    return restOrderItem;
                })
                .orElse(null);
    }
}
