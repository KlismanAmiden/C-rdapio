package com.example.cardapio.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.cardapio.Repository.FoodRepository;
import com.example.cardapio.entities.FoodRequestDTO;
import com.example.cardapio.entities.FoodResponseDTO;
import com.example.cardapio.entities.food;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("food")
public class foodController {

@Autowired
private FoodRepository repository;

@PostMapping
public void saveFood(@RequestBody FoodRequestDTO data) {
    food FoodData = new food(data);
    repository.save(FoodData);
    return ;
}


@GetMapping
public List<FoodResponseDTO> getAll(){

List<FoodResponseDTO> foodlist= repository.findAll().stream().map(FoodResponseDTO::new).toList();
return foodlist;

}

}
