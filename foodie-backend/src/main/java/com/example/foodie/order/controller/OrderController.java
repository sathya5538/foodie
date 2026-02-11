package com.example.foodie.order.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.example.foodie.order.dto.OrderRequestDto;
import com.example.foodie.order.dto.OrderResponseDto;
import com.example.foodie.order.service.OrderService;
import com.example.foodie.user.entity.User;
import java.util.List;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    
    @GetMapping("/my")
    public ResponseEntity<List<OrderResponseDto>> getMyOrders(
            Authentication authentication
    ) {
        User user = (User) authentication.getPrincipal();
        return ResponseEntity.ok(
                orderService.getOrdersForUser(user)
        );
    }


    // 🔐 PLACE ORDER (USER MUST BE LOGGED IN)
    @PostMapping
    public ResponseEntity<?> placeOrder(
            @RequestBody OrderRequestDto request,
            Authentication authentication
    ) {
        User user = (User) authentication.getPrincipal();

        return ResponseEntity.ok(
                orderService.placeOrder(user, request)
        );
    }
}
