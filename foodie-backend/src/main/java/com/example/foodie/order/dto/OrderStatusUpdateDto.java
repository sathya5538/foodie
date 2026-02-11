package com.example.foodie.order.dto;

import com.example.foodie.order.entity.OrderStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderStatusUpdateDto {
	private OrderStatus status;

}
