package com.example.foodie.admin.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.foodie.order.dto.OrderResponseDto;
import com.example.foodie.order.dto.OrderStatusUpdateDto;
import com.example.foodie.order.entity.OrderStatus;
import com.example.foodie.user.dto.UserResponseDto;
import com.example.foodie.user.service.UserService;

import com.example.foodie.order.service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin")
public class AdminController {
	
	private final UserService userService;
	  private final OrderService orderService;

	@GetMapping("/test")
	public String adminOnly() {
		return "ADMIN ACCESS GRANTED";
	}
	
	@GetMapping("/users")
	public List<UserResponseDto> getAllUsers() {
	    return userService.getAllUsers();
	}

	@GetMapping("/orders")
	public ResponseEntity<List<OrderResponseDto>> getAllOrders() {
	    return ResponseEntity.ok(orderService.getAllOrders());
	}

		
		@PutMapping("/promote/{userId}")
		public String promoteToAdmin(@PathVariable Long userId) {
		    userService.promoteToAdmin(userId);
		    return "USER PROMOTED TO ADMIN";
		
		   
	}
		
		@PutMapping("/orders/{orderId}/status")
		public ResponseEntity<OrderResponseDto> updateOrderStatus(
		        @PathVariable Long orderId,
		        @RequestBody OrderStatusUpdateDto request
		) {
		    return ResponseEntity.ok(
		            orderService.updateOrderStatus(orderId, request.getStatus())
		    );
		}
		@GetMapping("/orders/pending")
		public List<OrderResponseDto> getPendingOrders() {
		    return orderService.getOrdersByStatus(OrderStatus.PLACED);
		}

		@GetMapping("/orders/delivered")
		public List<OrderResponseDto> getDeliveredOrders() {
		    return orderService.getOrdersByStatus(OrderStatus.DELIVERED);
		}



}
