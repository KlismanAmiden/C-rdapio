package com.example.cardapio.entities;

public record FoodResponseDTO(Long id,String title,String image,Integer price) {

    public FoodResponseDTO(food food){
        this(food.getId(), food.getTitle(),food.getImage(), food.getPrice());
    }
}
