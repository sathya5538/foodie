package com.example.foodie.food.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class FoodResponseDto {
    private Long id;
    private String name;
    private String description;
    private double price;
   
}
