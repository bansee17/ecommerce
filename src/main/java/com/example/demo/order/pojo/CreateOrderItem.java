package com.example.demo.order.pojo;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOrderItem {

    private Long itemId;
    private Integer quantity;
}
