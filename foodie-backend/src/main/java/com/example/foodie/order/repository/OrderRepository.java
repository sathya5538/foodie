package com.example.foodie.order.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.foodie.order.entity.Order;
import com.example.foodie.order.entity.OrderStatus;
import com.example.foodie.user.entity.User;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
    // USER
    List<Order> findByUser(User user);

    // ✅ For USER: fetch orders with foods (fix lazy issue)
    @Query("SELECT o FROM Order o JOIN FETCH o.foods WHERE o.user = :user")
    List<Order> findByUserWithFoods(User user);

    // ✅ For ADMIN: all orders with foods
    @Query("SELECT o FROM Order o JOIN FETCH o.foods")
    

    
    List<Order> findAllWithFoods();
    
    List<Order> findByStatusIn(List<OrderStatus> statuses);
    
    List<Order> findByStatus(OrderStatus orderstatus);

	
    
    
   
	

}
