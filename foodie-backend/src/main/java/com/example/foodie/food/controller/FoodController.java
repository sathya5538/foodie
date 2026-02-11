package com.example.foodie.food.controller;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.foodie.food.dto.FoodRequestDto;
import com.example.foodie.food.dto.FoodResponseDto;
import com.example.foodie.food.service.FoodService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/foods")
@RequiredArgsConstructor
public class FoodController {

    private final FoodService foodService;
    
    @GetMapping("/paged")
    public Page<FoodResponseDto> getFoodsPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return foodService.getFoodsPaginated(page, size);
    }


    @PostMapping
    public FoodResponseDto addFood(@RequestBody FoodRequestDto request) {
        return foodService.addFood(request);
    }

    @GetMapping
    public List<FoodResponseDto> getAllFoods() {
        return foodService.getAllFoods();
    }

    @PutMapping("/{id}")
    public FoodResponseDto updateFood(
            @PathVariable Long id,
            @RequestBody FoodRequestDto request
    ) {
        return foodService.updateFood(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteFood(@PathVariable Long id) {
        foodService.deleteFood(id);
    }
}
