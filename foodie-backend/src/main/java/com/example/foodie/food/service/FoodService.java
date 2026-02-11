package com.example.foodie.food.service;




import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.foodie.food.dto.FoodRequestDto;
import com.example.foodie.food.dto.FoodResponseDto;
import com.example.foodie.food.entity.Food;
import com.example.foodie.food.repository.FoodRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FoodService {

    private final FoodRepository foodRepository;

    public FoodResponseDto addFood(FoodRequestDto request) {

        Food food = new Food();
        food.setName(request.getName());
        food.setDescription(request.getDescription());
        food.setPrice(request.getPrice());

        Food savedFood = foodRepository.save(food);

        return new FoodResponseDto(
                savedFood.getId(),
                savedFood.getName(),
                savedFood.getDescription(),
                savedFood.getPrice()
        );
    }
    
    

public Page<FoodResponseDto> getFoodsPaginated(int page, int size) {

    Pageable pageable = PageRequest.of(page, size);

    return foodRepository.findAll(pageable)
            .map(food -> new FoodResponseDto(
                    food.getId(),
                    food.getName(),
                    food.getDescription(),
                    food.getPrice()
            ));
}
    

    public List<FoodResponseDto> getAllFoods() {
        return foodRepository.findAll()
                .stream()
                .map(food -> new FoodResponseDto(
                        food.getId(),
                        food.getName(),
                        food.getDescription(),
                        food.getPrice()
                ))
                .toList();
    }

    public FoodResponseDto updateFood(Long id, FoodRequestDto request) {
        Food food = foodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found"));

        food.setName(request.getName());
        food.setDescription(request.getDescription());
        food.setPrice(request.getPrice());

        Food updated = foodRepository.save(food);

        return new FoodResponseDto(
                updated.getId(),
                updated.getName(),
                updated.getDescription(),
                updated.getPrice()
        );
    }

    public void deleteFood(Long id) {
        Food food = foodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found"));

        foodRepository.delete(food);
    }
}
