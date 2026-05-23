package com.example.cardapio.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cardapio.entities.food;

public interface FoodRepository extends JpaRepository<food,Long>{

}
