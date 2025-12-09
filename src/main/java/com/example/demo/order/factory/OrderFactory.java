package com.example.demo.order.factory;

import com.example.demo.order.OrderStatus;
import com.example.demo.order.pojo.CreateOrderRequest;
import com.example.demo.order.pojo.CreateOrderItem;
import com.example.demo.rest.model.RestCreateOrderRequest;
import com.example.demo.rest.model.RestCreateOrderItem;
import com.example.demo.rest.model.RestUpdateOrderRequest;

import java.util.stream.Collectors;

public class OrderFactory {

    public static CreateOrderRequest buildOrder(RestCreateOrderRequest restCreateOrderRequest) {
        return CreateOrderRequest.builder()
                .items(restCreateOrderRequest.getItems().stream()
                        .map(OrderFactory::mapCreateOrderItem)
                        .collect(Collectors.toList()))
                .build();
    }

    private static CreateOrderItem mapCreateOrderItem(RestCreateOrderItem item) {
        return CreateOrderItem.builder()
                .itemId(item.getItemId().longValue())
                .quantity(item.getQuantity())
                .build();
    }

    public static OrderStatus buildItemUpdate(RestUpdateOrderRequest restUpdateOrderRequest) {
        return OrderStatus.valueOf(restUpdateOrderRequest.getStatus().name());
    }
}
