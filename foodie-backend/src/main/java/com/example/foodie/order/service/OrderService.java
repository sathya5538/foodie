package com.example.foodie.order.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.foodie.food.entity.Food;
import com.example.foodie.food.repository.FoodRepository;
import com.example.foodie.order.dto.OrderRequestDto;
import com.example.foodie.order.dto.OrderResponseDto;
import com.example.foodie.order.entity.Order;
import com.example.foodie.order.entity.OrderStatus;
import com.example.foodie.order.repository.OrderRepository;
import com.example.foodie.user.entity.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final FoodRepository foodRepository;

    // ✅ PLACE ORDER
    public OrderResponseDto placeOrder(User user, OrderRequestDto request) {

        // 1️⃣ Fetch foods by IDs
        List<Food> foods = foodRepository.findAllById(request.getFoodIds());

        if (foods.isEmpty()) {
            throw new RuntimeException("No valid food items found");
        }

        // 2️⃣ Calculate total price
        double totalPrice = foods.stream()
                .mapToDouble(Food::getPrice)
                .sum();

        // 3️⃣ Create Order entity
        Order order = new Order();
        order.setUser(user);
        order.setFoods(foods);
        order.setTotalPrice(totalPrice);
        order.setStatus(OrderStatus.PLACED);
        order.setCreatedAt(LocalDateTime.now());

        // 4️⃣ Save order
        Order savedOrder = orderRepository.save(order);

        // 5️⃣ Convert to DTO (IMPORTANT)
        return new OrderResponseDto(
                savedOrder.getId(),
                savedOrder.getFoods()
                        .stream()
                        .map(Food::getName)
                        .toList(),
                savedOrder.getTotalPrice(),
                savedOrder.getStatus().name(),
                savedOrder.getCreatedAt()
        );
    }
    
    public List<OrderResponseDto> getAllOrders() {
        return orderRepository.findAllWithFoods()
                .stream()
                .map(order -> new OrderResponseDto(
                        order.getId(),
                        order.getFoods()
                                .stream()
                                .map(Food::getName)
                                .toList(),
                        order.getTotalPrice(),
                        order.getStatus().name(),
                        order.getCreatedAt()
                ))
                .toList();
    }
    
    public List<OrderResponseDto> getOrdersForUser(User user) {

        return orderRepository.findByUserWithFoods(user)
                .stream()
                .map(order -> new OrderResponseDto(
                        order.getId(),
                        order.getFoods()
                                .stream()
                                .map(food -> food.getName())
                                .toList(),
                        order.getTotalPrice(),
                        order.getStatus().name(),
                        order.getCreatedAt()
                ))
                .toList();
    }
        
        public List<OrderResponseDto> findOrdersForUsers(User user) {
        return orderRepository.findByUserId(user.getId())
                .stream()
                .map(order -> new OrderResponseDto(
                        order.getId(),
                        order.getFoods()
                                .stream()
                                .map(Food::getName)
                                .toList(),
                        order.getTotalPrice(),
                        order.getStatus().name(),
                        order.getCreatedAt()
                ))
                .toList();
        }
        
        public OrderResponseDto updateOrderStatus(Long orderId, OrderStatus status) {

            Order order = orderRepository.findById(orderId)
                    .orElseThrow(() -> new RuntimeException("Order not found"));

            order.setStatus(status);

            Order updated = orderRepository.save(order);

            return new OrderResponseDto(
                    updated.getId(),
                    updated.getFoods().stream()
                            .map(Food::getName)
                            .toList(),
                    updated.getTotalPrice(),
                    updated.getStatus().name(),
                    updated.getCreatedAt()
            );
        
    }

        public List<OrderResponseDto> getPendingOrders() {   //pending
 
            List<OrderStatus> pendingStatuses = List.of(
                    OrderStatus.PLACED,
                    OrderStatus.PREPARING,
                    OrderStatus.OUT_FOR_DELIVERY
            );

            return orderRepository.findByStatusIn(pendingStatuses)
                    .stream()
                    .map(order -> new OrderResponseDto(
                            order.getId(),
                            order.getFoods().stream()
                                    .map(Food::getName)
                                    .toList(),
                            order.getTotalPrice(),
                            order.getStatus().name(),
                            order.getCreatedAt()
                    ))
                    .toList();
        }

        public List<OrderResponseDto> getDeliveredOrders() {    //delivered

            return orderRepository.findByStatus(OrderStatus.DELIVERED)
                    .stream()
                    .map(order -> new OrderResponseDto(
                            order.getId(),
                            order.getFoods().stream()
                                    .map(Food::getName)
                                    .toList(),
                            order.getTotalPrice(),
                            order.getStatus().name(),
                            order.getCreatedAt()
                    ))
                    .toList();
        }
        
     // ✅ ADMIN: get orders by status
        public List<OrderResponseDto> getOrdersByStatus(OrderStatus status) {
            return orderRepository.findByStatus(status)
                    .stream()
                    .map(order -> new OrderResponseDto(
                            order.getId(),
                            order.getFoods().stream()
                                    .map(food -> food.getName())
                                    .toList(),
                            order.getTotalPrice(),
                            order.getStatus().name(),
                            order.getCreatedAt()
                    ))
                    .toList();
        }


    }

