package com.example.foodie.order.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class OrderResponseDto {

    private Long orderId;
    private List<String> foods;
    private double totalPrice;
    private String status;
    private LocalDateTime createdAt;
}
